package com.groupeisi.company.controller;

import com.groupeisi.company.dto.UserAccountDto;
import com.groupeisi.company.service.UserAccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "UserAccount", description = "Gestion des utilisateurs")
@SecurityRequirement(name = "bearerAuth")
public class UserAccountController {

    private final UserAccountService userAccountService;

    @PostMapping
    @Operation(summary = "Créer un utilisateur")
    public ResponseEntity<UserAccountDto> create(@Valid @RequestBody UserAccountDto dto) {
        log.info("[UserAccountController] POST /api/users");
        return ResponseEntity.status(HttpStatus.CREATED).body(userAccountService.create(dto));
    }

    @GetMapping
    @Operation(summary = "Récupérer tous les utilisateurs")
    public ResponseEntity<List<UserAccountDto>> getAll() {
        log.info("[UserAccountController] GET /api/users");
        return ResponseEntity.ok(userAccountService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un utilisateur par ID")
    public ResponseEntity<UserAccountDto> getById(@PathVariable Long id) {
        log.info("[UserAccountController] GET /api/users/{}", id);
        return ResponseEntity.ok(userAccountService.getById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un utilisateur")
    public ResponseEntity<UserAccountDto> update(@PathVariable Long id, @Valid @RequestBody UserAccountDto dto) {
        log.info("[UserAccountController] PUT /api/users/{}", id);
        return ResponseEntity.ok(userAccountService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un utilisateur")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("[UserAccountController] DELETE /api/users/{}", id);
        userAccountService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
