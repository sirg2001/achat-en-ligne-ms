package com.groupeisi.company.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProduitsDto {
    private Long id;

    @NotBlank(message = "La référence est obligatoire")
    private String ref;

    @NotBlank(message = "Le nom est obligatoire")
    private String name;

    @PositiveOrZero(message = "Le stock doit être positif ou zéro")
    private double stock;

    @NotNull(message = "L'utilisateur est obligatoire")
    private Long userId;
}
