package com.groupeisi.company.service;

import com.groupeisi.company.dto.UserAccountDto;
import com.groupeisi.company.entities.UserAccount;
import com.groupeisi.company.mapper.UserAccountMapper;
import com.groupeisi.company.repository.UserAccountRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class UserAccountService {

    private final UserAccountRepository userAccountRepository;
    private final UserAccountMapper userAccountMapper;
    private final PasswordEncoder passwordEncoder;

    @CacheEvict(value = "userAccounts", allEntries = true)
    public UserAccountDto create(UserAccountDto dto) {
        log.info("[UserAccountService] Création utilisateur: {}", dto.getEmail());
        if (userAccountRepository.existsByEmail(dto.getEmail()))
            throw new RuntimeException("Email déjà utilisé: " + dto.getEmail());

        UserAccount entity = userAccountMapper.toEntity(dto);
        entity.setPassword(passwordEncoder.encode(dto.getPassword()));
        UserAccount saved = userAccountRepository.save(entity);
        log.info("[UserAccountService] Utilisateur créé ID={}", saved.getId());
        return userAccountMapper.toDto(saved);
    }

    @Cacheable(value = "userAccounts")
    @Transactional(readOnly = true)
    public List<UserAccountDto> getAll() {
        log.info("[UserAccountService] Récupération de tous les utilisateurs");
        return userAccountMapper.toDtoList(userAccountRepository.findAll());
    }

    @Cacheable(value = "userAccount", key = "#id")
    @Transactional(readOnly = true)
    public UserAccountDto getById(Long id) {
        log.info("[UserAccountService] Récupération utilisateur ID={}", id);
        UserAccount entity = userAccountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé: " + id));
        return userAccountMapper.toDto(entity);
    }

    @Caching(evict = {
            @CacheEvict(value = "userAccounts", allEntries = true),
            @CacheEvict(value = "userAccount", key = "#id")
    })
    public UserAccountDto update(Long id, UserAccountDto dto) {
        log.info("[UserAccountService] Mise à jour utilisateur ID={}", id);
        UserAccount existing = userAccountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé: " + id));
        userAccountMapper.updateEntityFromDto(dto, existing);
        if (dto.getPassword() != null && !dto.getPassword().isBlank())
            existing.setPassword(passwordEncoder.encode(dto.getPassword()));
        return userAccountMapper.toDto(userAccountRepository.save(existing));
    }

    @Caching(evict = {
            @CacheEvict(value = "userAccounts", allEntries = true),
            @CacheEvict(value = "userAccount", key = "#id")
    })
    public void delete(Long id) {
        log.info("[UserAccountService] Suppression utilisateur ID={}", id);
        if (!userAccountRepository.existsById(id))
            throw new RuntimeException("Utilisateur non trouvé: " + id);
        userAccountRepository.deleteById(id);
    }
}
