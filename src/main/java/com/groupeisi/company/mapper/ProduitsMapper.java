package com.groupeisi.company.mapper;

import com.groupeisi.company.dto.ProduitsDto;
import com.groupeisi.company.entities.Produits;
import com.groupeisi.company.entities.UserAccount;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProduitsMapper {

    public ProduitsDto toDto(Produits entity) {
        if (entity == null) return null;
        ProduitsDto dto = new ProduitsDto();
        dto.setId(entity.getId());
        dto.setRef(entity.getRef());
        dto.setName(entity.getName());
        dto.setStock(entity.getStock());
        if (entity.getUser() != null) dto.setUserId(entity.getUser().getId());
        return dto;
    }

    public Produits toEntity(ProduitsDto dto) {
        if (dto == null) return null;
        Produits entity = new Produits();
        entity.setId(dto.getId());
        entity.setRef(dto.getRef());
        entity.setName(dto.getName());
        entity.setStock(dto.getStock());
        if (dto.getUserId() != null) {
            UserAccount user = new UserAccount();
            user.setId(dto.getUserId());
            entity.setUser(user);
        }
        return entity;
    }

    public List<ProduitsDto> toDtoList(List<Produits> entities) {
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }

    public void updateEntityFromDto(ProduitsDto dto, Produits entity) {
        if (dto.getRef() != null)   entity.setRef(dto.getRef());
        if (dto.getName() != null)  entity.setName(dto.getName());
        if (dto.getStock() > 0)     entity.setStock(dto.getStock());
    }
}
