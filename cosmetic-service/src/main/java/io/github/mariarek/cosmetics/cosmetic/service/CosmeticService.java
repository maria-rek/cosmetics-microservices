package io.github.mariarek.cosmetics.cosmetic.service;

import io.github.mariarek.cosmetics.brand.repository.BrandRepository;
import io.github.mariarek.cosmetics.cosmetic.entity.Cosmetic;
import io.github.mariarek.cosmetics.cosmetic.repository.CosmeticRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CosmeticService {

    private final CosmeticRepository cosmeticRepository;
    private final BrandRepository brandRepository;

    public CosmeticService(CosmeticRepository cosmeticRepository, BrandRepository brandRepository) {
        this.cosmeticRepository = cosmeticRepository;
        this.brandRepository = brandRepository;
    }

    public List<Cosmetic> findAll() {
        return cosmeticRepository.findAll();
    }

    public Optional<Cosmetic> findCosmeticById(UUID id) {
        return cosmeticRepository.findById(id);
    }

    public Optional<List<Cosmetic>> findCosmeticsByBrandId(UUID brandId) {
        return brandRepository.findById(brandId).map(cosmeticRepository::findByBrand);
    }

    public void addCosmetic(Cosmetic cosmetic) {
        cosmeticRepository.save(cosmetic);
    }

    public void deleteCosmetic(Cosmetic cosmetic) {
        cosmeticRepository.delete(cosmetic);
    }
}
