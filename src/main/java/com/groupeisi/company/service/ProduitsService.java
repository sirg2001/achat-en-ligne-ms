package com.groupeisi.company.service;

import com.groupeisi.company.dto.ProduitsDto;
import com.groupeisi.company.entities.Produits;
import com.groupeisi.company.mapper.ProduitsMapper;
import com.groupeisi.company.repository.ProduitsRepository;
import com.groupeisi.company.repository.UserAccountRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ProduitsService {

    private final ProduitsRepository produitsRepository;
    private final UserAccountRepository userAccountRepository;
    private final ProduitsMapper produitsMapper;

    @CacheEvict(value = "produits", allEntries = true)
    public ProduitsDto create(ProduitsDto dto) {
        log.info("[ProduitsService] Création produit ref={}", dto.getRef());
        if (produitsRepository.existsByRef(dto.getRef()))
            throw new RuntimeException("Référence déjà existante: " + dto.getRef());

        Produits entity = produitsMapper.toEntity(dto);
        entity.setUser(userAccountRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé: " + dto.getUserId())));
        Produits saved = produitsRepository.save(entity);
        log.info("[ProduitsService] Produit créé ID={}", saved.getId());
        return produitsMapper.toDto(saved);
    }

    @Cacheable(value = "produits")
    @Transactional(readOnly = true)
    public List<ProduitsDto> getAll() {
        log.info("[ProduitsService] Récupération de tous les produits");
        return produitsMapper.toDtoList(produitsRepository.findAll());
    }

    @Cacheable(value = "produit", key = "#id")
    @Transactional(readOnly = true)
    public ProduitsDto getById(Long id) {
        log.info("[ProduitsService] Récupération produit ID={}", id);
        return produitsMapper.toDto(produitsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé: " + id)));
    }

    @Cacheable(value = "produitRef", key = "#ref")
    @Transactional(readOnly = true)
    public ProduitsDto getByRef(String ref) {
        return produitsMapper.toDto(produitsRepository.findByRef(ref)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé ref=" + ref)));
    }

    @Transactional(readOnly = true)
    public List<ProduitsDto> getByUserId(Long userId) {
        return produitsMapper.toDtoList(produitsRepository.findByUserId(userId));
    }

    @Caching(evict = {
            @CacheEvict(value = "produits", allEntries = true),
            @CacheEvict(value = "produit", key = "#id"),
            @CacheEvict(value = "produitRef", allEntries = true)
    })
    public ProduitsDto update(Long id, ProduitsDto dto) {
        log.info("[ProduitsService] Mise à jour produit ID={}", id);
        Produits existing = produitsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé: " + id));
        produitsMapper.updateEntityFromDto(dto, existing);
        if (dto.getUserId() != null)
            existing.setUser(userAccountRepository.findById(dto.getUserId()).orElseThrow());
        return produitsMapper.toDto(produitsRepository.save(existing));
    }

    @Caching(evict = {
            @CacheEvict(value = "produits", allEntries = true),
            @CacheEvict(value = "produit", key = "#id"),
            @CacheEvict(value = "produitRef", allEntries = true)
    })
    public void delete(Long id) {
        log.info("[ProduitsService] Suppression produit ID={}", id);
        if (!produitsRepository.existsById(id))
            throw new RuntimeException("Produit non trouvé: " + id);
        produitsRepository.deleteById(id);
    }
}
