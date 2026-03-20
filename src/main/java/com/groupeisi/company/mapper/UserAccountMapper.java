package com.groupeisi.company.mapper;

import com.groupeisi.company.dto.UserAccountDto;
import com.groupeisi.company.entities.UserAccount;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class UserAccountMapper {

    public UserAccountDto toDto(UserAccount entity) {
        if (entity == null) return null;
        UserAccountDto dto = new UserAccountDto();
        dto.setId(entity.getId());
        dto.setEmail(entity.getEmail());
        dto.setPassword(entity.getPassword());
        return dto;
    }

    public UserAccount toEntity(UserAccountDto dto) {
        if (dto == null) return null;
        UserAccount entity = new UserAccount();
        entity.setId(dto.getId());
        entity.setEmail(dto.getEmail());
        entity.setPassword(dto.getPassword());
        return entity;
    }

    public List<UserAccountDto> toDtoList(List<UserAccount> entities) {
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }

    public void updateEntityFromDto(UserAccountDto dto, UserAccount entity) {
        if (dto.getEmail() != null)    entity.setEmail(dto.getEmail());
        if (dto.getPassword() != null) entity.setPassword(dto.getPassword());
    }
}
