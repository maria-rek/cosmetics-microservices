package org.example.services;

import org.example.entities.Brand;
import org.example.entities.Cosmetic;
import org.example.repositories.CosmeticRepository;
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
