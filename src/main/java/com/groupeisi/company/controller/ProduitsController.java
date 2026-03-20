package com.groupeisi.company.controller;

import com.groupeisi.company.dto.ProduitsDto;
import com.groupeisi.company.service.ProduitsService;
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
@RequestMapping("/api/produits")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Produits", description = "Gestion des produits")
@SecurityRequirement(name = "bearerAuth")
public class ProduitsController {

    private final ProduitsService produitsService;

    @PostMapping
    @Operation(summary = "Créer un produit")
    public ResponseEntity<ProduitsDto> create(@Valid @RequestBody ProduitsDto dto) {
        log.info("[ProduitsController] POST /api/produits");
        return ResponseEntity.status(HttpStatus.CREATED).body(produitsService.create(dto));
    }

    @GetMapping
    @Operation(summary = "Récupérer tous les produits")
    public ResponseEntity<List<ProduitsDto>> getAll() {
        log.info("[ProduitsController] GET /api/produits");
        return ResponseEntity.ok(produitsService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un produit par ID")
    public ResponseEntity<ProduitsDto> getById(@PathVariable Long id) {
        log.info("[ProduitsController] GET /api/produits/{}", id);
        return ResponseEntity.ok(produitsService.getById(id));
    }

    @GetMapping("/ref/{ref}")
    @Operation(summary = "Récupérer un produit par référence")
    public ResponseEntity<ProduitsDto> getByRef(@PathVariable String ref) {
        log.info("[ProduitsController] GET /api/produits/ref/{}", ref);
        return ResponseEntity.ok(produitsService.getByRef(ref));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Récupérer les produits d'un utilisateur")
    public ResponseEntity<List<ProduitsDto>> getByUserId(@PathVariable Long userId) {
        log.info("[ProduitsController] GET /api/produits/user/{}", userId);
        return ResponseEntity.ok(produitsService.getByUserId(userId));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un produit")
    public ResponseEntity<ProduitsDto> update(@PathVariable Long id, @Valid @RequestBody ProduitsDto dto) {
        log.info("[ProduitsController] PUT /api/produits/{}", id);
        return ResponseEntity.ok(produitsService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un produit")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("[ProduitsController] DELETE /api/produits/{}", id);
        produitsService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
