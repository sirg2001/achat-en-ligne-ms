package com.groupeisi.company.controller;

import com.groupeisi.company.dto.AuthRequestDto;
import com.groupeisi.company.dto.AuthResponseDto;
import com.groupeisi.company.dto.UserAccountDto;
import com.groupeisi.company.entities.UserAccount;
import com.groupeisi.company.repository.UserAccountRepository;
import com.groupeisi.company.security.JwtUtil;
import com.groupeisi.company.service.UserAccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Authentification", description = "Login et inscription")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserAccountService userAccountService;
    private final UserAccountRepository userAccountRepository;

    // ==================== LOGIN ====================
    @PostMapping("/login")
    @Operation(summary = "Se connecter et obtenir un token JWT")
    public ResponseEntity<?> login(@Valid @RequestBody AuthRequestDto request) {
        log.info("[AuthController] Tentative de connexion: {}", request.getEmail());
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );
        } catch (BadCredentialsException e) {
            log.error("[AuthController] Identifiants incorrects pour: {}", request.getEmail());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Email ou mot de passe incorrect");
        }

        String token = jwtUtil.generateToken(request.getEmail());

        UserAccount user = userAccountRepository.findByEmail(request.getEmail()).orElseThrow();

        AuthResponseDto response = AuthResponseDto.builder()
                .token(token)
                .type("Bearer")
                .email(user.getEmail())
                .userId(user.getId())
                .build();

        log.info("[AuthController] Connexion réussie pour: {}", request.getEmail());
        return ResponseEntity.ok(response);
    }

    // ==================== REGISTER ====================
    @PostMapping("/register")
    @Operation(summary = "Créer un nouveau compte utilisateur")
    public ResponseEntity<UserAccountDto> register(@Valid @RequestBody UserAccountDto dto) {
        log.info("[AuthController] Inscription d'un nouvel utilisateur: {}", dto.getEmail());
        UserAccountDto created = userAccountService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}
