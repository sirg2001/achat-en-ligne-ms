package com.groupeisi.company.service;

import com.groupeisi.company.dto.VentesDto;
import com.groupeisi.company.entities.Ventes;
import com.groupeisi.company.mapper.VentesMapper;
import com.groupeisi.company.repository.ProduitsRepository;
import com.groupeisi.company.repository.UserAccountRepository;
import com.groupeisi.company.repository.VentesRepository;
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
public class VentesService {

    private final VentesRepository ventesRepository;
    private final ProduitsRepository produitsRepository;
    private final UserAccountRepository userAccountRepository;
    private final VentesMapper ventesMapper;

    @CacheEvict(value = "ventes", allEntries = true)
    public VentesDto create(VentesDto dto) {
        log.info("[VentesService] Création vente userId={}", dto.getUserId());
        Ventes entity = new Ventes();
        entity.setDateP(dto.getDateP());
        entity.setQuantity(dto.getQuantity());
        entity.setProduct(produitsRepository.findById(dto.getProductId())
                .orElseThrow(() -> new RuntimeException("Produit non trouvé: " + dto.getProductId())));
        entity.setUser(userAccountRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé: " + dto.getUserId())));
        Ventes saved = ventesRepository.save(entity);
        log.info("[VentesService] Vente créée ID={}", saved.getId());
        return ventesMapper.toDto(saved);
    }

    @Cacheable(value = "ventes")
    @Transactional(readOnly = true)
    public List<VentesDto> getAll() {
        log.info("[VentesService] Récupération de toutes les ventes");
        return ventesMapper.toDtoList(ventesRepository.findAll());
    }

    @Cacheable(value = "vente", key = "#id")
    @Transactional(readOnly = true)
    public VentesDto getById(Long id) {
        log.info("[VentesService] Récupération vente ID={}", id);
        return ventesMapper.toDto(ventesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vente non trouvée: " + id)));
    }

    @Transactional(readOnly = true)
    public List<VentesDto> getByUserId(Long userId) {
        return ventesMapper.toDtoList(ventesRepository.findByUserId(userId));
    }

    @Transactional(readOnly = true)
    public List<VentesDto> getByProductId(Long productId) {
        return ventesMapper.toDtoList(ventesRepository.findByProductId(productId));
    }

    @Caching(evict = {
            @CacheEvict(value = "ventes", allEntries = true),
            @CacheEvict(value = "vente", key = "#id")
    })
    public VentesDto update(Long id, VentesDto dto) {
        log.info("[VentesService] Mise à jour vente ID={}", id);
        Ventes existing = ventesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vente non trouvée: " + id));
        if (dto.getDateP() != null)    existing.setDateP(dto.getDateP());
        if (dto.getQuantity() > 0)     existing.setQuantity(dto.getQuantity());
        if (dto.getProductId() != null)
            existing.setProduct(produitsRepository.findById(dto.getProductId()).orElseThrow());
        if (dto.getUserId() != null)
            existing.setUser(userAccountRepository.findById(dto.getUserId()).orElseThrow());
        return ventesMapper.toDto(ventesRepository.save(existing));
    }

    @Caching(evict = {
            @CacheEvict(value = "ventes", allEntries = true),
            @CacheEvict(value = "vente", key = "#id")
    })
    public void delete(Long id) {
        log.info("[VentesService] Suppression vente ID={}", id);
        if (!ventesRepository.existsById(id))
            throw new RuntimeException("Vente non trouvée: " + id);
        ventesRepository.deleteById(id);
    }
}
