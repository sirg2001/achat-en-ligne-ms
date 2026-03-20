package com.groupeisi.company.repository;

import com.groupeisi.company.entities.Produits;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProduitsRepository extends JpaRepository<Produits, Long> {
    Optional<Produits> findByRef(String ref);
    List<Produits> findByUserId(Long userId);
    boolean existsByRef(String ref);
}
