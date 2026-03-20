package com.groupeisi.company.controller;

import com.groupeisi.company.dto.VentesDto;
import com.groupeisi.company.service.VentesService;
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
@RequestMapping("/api/ventes")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Ventes", description = "Gestion des ventes")
@SecurityRequirement(name = "bearerAuth")
public class VentesController {

    private final VentesService ventesService;

    @PostMapping
    @Operation(summary = "Créer une vente")
    public ResponseEntity<VentesDto> create(@Valid @RequestBody VentesDto dto) {
        log.info("[VentesController] POST /api/ventes");
        return ResponseEntity.status(HttpStatus.CREATED).body(ventesService.create(dto));
    }

    @GetMapping
    @Operation(summary = "Récupérer toutes les ventes")
    public ResponseEntity<List<VentesDto>> getAll() {
        log.info("[VentesController] GET /api/ventes");
        return ResponseEntity.ok(ventesService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une vente par ID")
    public ResponseEntity<VentesDto> getById(@PathVariable Long id) {
        log.info("[VentesController] GET /api/ventes/{}", id);
        return ResponseEntity.ok(ventesService.getById(id));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Récupérer les ventes d'un utilisateur")
    public ResponseEntity<List<VentesDto>> getByUserId(@PathVariable Long userId) {
        log.info("[VentesController] GET /api/ventes/user/{}", userId);
        return ResponseEntity.ok(ventesService.getByUserId(userId));
    }

    @GetMapping("/product/{productId}")
    @Operation(summary = "Récupérer les ventes d'un produit")
    public ResponseEntity<List<VentesDto>> getByProductId(@PathVariable Long productId) {
        log.info("[VentesController] GET /api/ventes/product/{}", productId);
        return ResponseEntity.ok(ventesService.getByProductId(productId));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une vente")
    public ResponseEntity<VentesDto> update(@PathVariable Long id, @Valid @RequestBody VentesDto dto) {
        log.info("[VentesController] PUT /api/ventes/{}", id);
        return ResponseEntity.ok(ventesService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une vente")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("[VentesController] DELETE /api/ventes/{}", id);
        ventesService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
