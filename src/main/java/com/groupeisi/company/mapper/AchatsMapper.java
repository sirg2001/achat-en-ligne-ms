package com.groupeisi.company.mapper;

import com.groupeisi.company.dto.AchatsDto;
import com.groupeisi.company.entities.Achats;
import com.groupeisi.company.entities.Produits;
import com.groupeisi.company.entities.UserAccount;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AchatsMapper {

    public AchatsDto toDto(Achats entity) {
        if (entity == null) return null;
        AchatsDto dto = new AchatsDto();
        dto.setId(entity.getId());
        dto.setDateP(entity.getDateP());
        dto.setQuantity(entity.getQuantity());
        if (entity.getProduct() != null) dto.setProductId(entity.getProduct().getId());
        if (entity.getUser() != null)    dto.setUserId(entity.getUser().getId());
        return dto;
    }

    public Achats toEntity(AchatsDto dto) {
        if (dto == null) return null;
        Achats entity = new Achats();
        entity.setId(dto.getId());
        entity.setDateP(dto.getDateP());
        entity.setQuantity(dto.getQuantity());
        if (dto.getProductId() != null) {
            Produits product = new Produits();
            product.setId(dto.getProductId());
            entity.setProduct(product);
        }
        if (dto.getUserId() != null) {
            UserAccount user = new UserAccount();
            user.setId(dto.getUserId());
            entity.setUser(user);
        }
        return entity;
    }

    public List<AchatsDto> toDtoList(List<Achats> entities) {
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }

    public void updateEntityFromDto(AchatsDto dto, Achats entity) {
        if (dto.getDateP() != null)    entity.setDateP(dto.getDateP());
        if (dto.getQuantity() > 0)     entity.setQuantity(dto.getQuantity());
    }
}
