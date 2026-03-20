package com.groupeisi.company.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AchatsDto {
    private Long id;

    @NotNull(message = "La date est obligatoire")
    private Date dateP;

    @Positive(message = "La quantité doit être positive")
    private double quantity;

    @NotNull(message = "Le produit est obligatoire")
    private Long productId;

    @NotNull(message = "L'utilisateur est obligatoire")
    private Long userId;
}
