package org.example.cosmetic.service;

import org.example.brand.entity.Brand;
import org.example.brand.repository.BrandRepository;
import org.example.cosmetic.entity.Cosmetic;
import org.example.cosmetic.repository.CosmeticRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CosmeticService {
    private final CosmeticRepository cosmeticRepository;
    private final BrandRepository brandRepository;

    @Autowired
    public CosmeticService(CosmeticRepository cosmeticRepository, BrandRepository brandRepository) {
        this.cosmeticRepository = cosmeticRepository;
        this.brandRepository = brandRepository;
    }

    public List<Cosmetic> findAll() {
        return cosmeticRepository.findAll();
    }

    public void addCosmetic(Cosmetic cosmetic) {
        cosmeticRepository.save(cosmetic);
    }

    public void deleteCosmetic(Cosmetic cosmetic) {
        cosmeticRepository.delete(cosmetic);
    }

    public List<Cosmetic>  findByBrand(Brand brand) {
        return cosmeticRepository.findByBrand(brand);
    }

    public Optional<List<Cosmetic>> findCosmeticsByBrandId(UUID id) {
        Optional<Brand> brand = brandRepository.findById(id);
        if(brand.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(cosmeticRepository.findByBrand(brand.get()));
    }

    public Optional<Cosmetic> findCosmeticById(UUID id) {
        return cosmeticRepository.findById(id);
    }

}
