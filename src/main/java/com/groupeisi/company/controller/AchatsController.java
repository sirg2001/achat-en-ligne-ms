package com.groupeisi.company.controller;

import com.groupeisi.company.dto.AchatsDto;
import com.groupeisi.company.service.AchatsService;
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
@RequestMapping("/api/achats")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Achats", description = "Gestion des achats")
@SecurityRequirement(name = "bearerAuth")
public class AchatsController {

    private final AchatsService achatsService;

    @PostMapping
    @Operation(summary = "Créer un achat")
    public ResponseEntity<AchatsDto> create(@Valid @RequestBody AchatsDto dto) {
        log.info("[AchatsController] POST /api/achats");
        return ResponseEntity.status(HttpStatus.CREATED).body(achatsService.create(dto));
    }

    @GetMapping
    @Operation(summary = "Récupérer tous les achats")
    public ResponseEntity<List<AchatsDto>> getAll() {
        log.info("[AchatsController] GET /api/achats");
        return ResponseEntity.ok(achatsService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un achat par ID")
    public ResponseEntity<AchatsDto> getById(@PathVariable Long id) {
        log.info("[AchatsController] GET /api/achats/{}", id);
        return ResponseEntity.ok(achatsService.getById(id));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Récupérer les achats d'un utilisateur")
    public ResponseEntity<List<AchatsDto>> getByUserId(@PathVariable Long userId) {
        log.info("[AchatsController] GET /api/achats/user/{}", userId);
        return ResponseEntity.ok(achatsService.getByUserId(userId));
    }

    @GetMapping("/product/{productId}")
    @Operation(summary = "Récupérer les achats d'un produit")
    public ResponseEntity<List<AchatsDto>> getByProductId(@PathVariable Long productId) {
        log.info("[AchatsController] GET /api/achats/product/{}", productId);
        return ResponseEntity.ok(achatsService.getByProductId(productId));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un achat")
    public ResponseEntity<AchatsDto> update(@PathVariable Long id, @Valid @RequestBody AchatsDto dto) {
        log.info("[AchatsController] PUT /api/achats/{}", id);
        return ResponseEntity.ok(achatsService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un achat")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("[AchatsController] DELETE /api/achats/{}", id);
        achatsService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
