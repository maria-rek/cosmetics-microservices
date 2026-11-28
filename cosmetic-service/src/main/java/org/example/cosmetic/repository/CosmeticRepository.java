package org.example.cosmetic.repository;

import org.example.brand.entity.Brand;
import org.example.cosmetic.entity.Cosmetic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CosmeticRepository extends JpaRepository<Cosmetic, UUID> {
    List<Cosmetic> findByBrand(Brand brand);
}
