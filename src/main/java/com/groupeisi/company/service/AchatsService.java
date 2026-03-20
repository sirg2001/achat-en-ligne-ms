package com.groupeisi.company.service;

import com.groupeisi.company.dto.AchatsDto;
import com.groupeisi.company.entities.Achats;
import com.groupeisi.company.mapper.AchatsMapper;
import com.groupeisi.company.repository.AchatsRepository;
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
public class AchatsService {

    private final AchatsRepository achatsRepository;
    private final ProduitsRepository produitsRepository;
    private final UserAccountRepository userAccountRepository;
    private final AchatsMapper achatsMapper;

    @CacheEvict(value = "achats", allEntries = true)
    public AchatsDto create(AchatsDto dto) {
        log.info("[AchatsService] Création achat userId={}", dto.getUserId());
        Achats entity = new Achats();
        entity.setDateP(dto.getDateP());
        entity.setQuantity(dto.getQuantity());
        entity.setProduct(produitsRepository.findById(dto.getProductId())
                .orElseThrow(() -> new RuntimeException("Produit non trouvé: " + dto.getProductId())));
        entity.setUser(userAccountRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé: " + dto.getUserId())));
        Achats saved = achatsRepository.save(entity);
        log.info("[AchatsService] Achat créé ID={}", saved.getId());
        return achatsMapper.toDto(saved);
    }

    @Cacheable(value = "achats")
    @Transactional(readOnly = true)
    public List<AchatsDto> getAll() {
        log.info("[AchatsService] Récupération de tous les achats");
        return achatsMapper.toDtoList(achatsRepository.findAll());
    }

    @Cacheable(value = "achat", key = "#id")
    @Transactional(readOnly = true)
    public AchatsDto getById(Long id) {
        log.info("[AchatsService] Récupération achat ID={}", id);
        return achatsMapper.toDto(achatsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Achat non trouvé: " + id)));
    }

    @Transactional(readOnly = true)
    public List<AchatsDto> getByUserId(Long userId) {
        return achatsMapper.toDtoList(achatsRepository.findByUserId(userId));
    }

    @Transactional(readOnly = true)
    public List<AchatsDto> getByProductId(Long productId) {
        return achatsMapper.toDtoList(achatsRepository.findByProductId(productId));
    }

    @Caching(evict = {
            @CacheEvict(value = "achats", allEntries = true),
            @CacheEvict(value = "achat", key = "#id")
    })
    public AchatsDto update(Long id, AchatsDto dto) {
        log.info("[AchatsService] Mise à jour achat ID={}", id);
        Achats existing = achatsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Achat non trouvé: " + id));
        if (dto.getDateP() != null)    existing.setDateP(dto.getDateP());
        if (dto.getQuantity() > 0)     existing.setQuantity(dto.getQuantity());
        if (dto.getProductId() != null)
            existing.setProduct(produitsRepository.findById(dto.getProductId()).orElseThrow());
        if (dto.getUserId() != null)
            existing.setUser(userAccountRepository.findById(dto.getUserId()).orElseThrow());
        return achatsMapper.toDto(achatsRepository.save(existing));
    }

    @Caching(evict = {
            @CacheEvict(value = "achats", allEntries = true),
            @CacheEvict(value = "achat", key = "#id")
    })
    public void delete(Long id) {
        log.info("[AchatsService] Suppression achat ID={}", id);
        if (!achatsRepository.existsById(id))
            throw new RuntimeException("Achat non trouvé: " + id);
        achatsRepository.deleteById(id);
    }
}
