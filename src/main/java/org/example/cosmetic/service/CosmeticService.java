package org.example.cosmetic.service;

import org.example.brand.entity.Brand;
import org.example.cosmetic.entity.Cosmetic;
import org.example.cosmetic.repository.CosmeticRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CosmeticService {
    private final CosmeticRepository cosmeticRepository;

    @Autowired
    public CosmeticService(CosmeticRepository cosmeticRepository) {
        this.cosmeticRepository = cosmeticRepository;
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
}
