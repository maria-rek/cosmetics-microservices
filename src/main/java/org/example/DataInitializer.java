package org.example;

import jakarta.annotation.PostConstruct;
import org.example.brand.entity.Brand;
import org.example.cosmetic.entity.Cosmetic;
import org.example.brand.service.BrandService;
import org.example.cosmetic.service.CosmeticService;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer {

    private final BrandService brandService;
    private final CosmeticService cosmeticService;

    public DataInitializer(BrandService brandService, CosmeticService cosmeticService) {
        this.brandService = brandService;
        this.cosmeticService = cosmeticService;
    }

    @PostConstruct
    public void init() throws Exception {
        List<Brand> brands = Data.createBrands();
        for (Brand brand : brands) {
            brandService.save(brand);
        }

        List<Cosmetic> cosmetics = Data.createCosmetics();
        List<Cosmetic> cosmeticWithBrand = Data.addBrandsToCosmetics(cosmetics, brands);
        for (Cosmetic cosmetic : cosmeticWithBrand) {
            cosmeticService.addCosmetic(cosmetic);
        }
    }


}
