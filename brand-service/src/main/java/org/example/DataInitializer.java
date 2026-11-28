package org.example;

import jakarta.annotation.PostConstruct;
import org.example.brand.entity.Brand;
import org.example.brand.service.BrandService;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer {

    private final BrandService brandService;

    public DataInitializer(BrandService brandService) {
        this.brandService = brandService;
    }

    @PostConstruct
    public void init() throws Exception {
        List<Brand> brands = Data.createBrands();
        for (Brand brand : brands) {
            brandService.save(brand);
        }
    }
}