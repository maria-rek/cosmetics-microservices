package org.example;

import jakarta.annotation.PostConstruct;
import org.example.entities.Brand;
import org.example.entities.Cosmetic;
import org.example.services.BrandService;
import org.example.services.CosmeticService;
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
