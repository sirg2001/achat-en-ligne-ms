package com.groupeisi.company.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponseDto {
    private String token;
    private String type = "Bearer";
    private String email;
    private Long userId;
}
