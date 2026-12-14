package io.github.mariarek.cosmetics.brand.service;

import io.github.mariarek.cosmetics.brand.entity.Brand;
import io.github.mariarek.cosmetics.brand.repository.BrandRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BrandService {
    private final BrandRepository brandRepository;

    @Autowired
    public BrandService(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    public List<Brand> findAll() {
        return brandRepository.findAll();
    }

    public void save(Brand brand) {
        brandRepository.save(brand);
    }

    public void delete(Brand brand) { brandRepository.delete(brand); }

    public Optional<Brand> findById(UUID id) { return brandRepository.findById(id); }


}
