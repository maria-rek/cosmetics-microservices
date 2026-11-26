package org.example;

import org.example.brand.entity.Brand;
import org.example.cosmetic.entity.Cosmetic;

import java.util.ArrayList;
import java.util.List;

public class Data {
    public static List<Brand> createBrands(){
        List<Brand> brands = new ArrayList<>();

        Brand kikoMilano = Brand.builder()
                .name("Kiko Milano")
                .foundedYear(1997)
                .country("Italy")
                .build();

        Brand inglot = Brand.builder()
                .name("Inglot")
                .foundedYear(1983)
                .country("Poland")
                .build();

        Brand rareBeauty = Brand.builder()
                .name("Rare Beauty")
                .foundedYear(2020)
                .country("United States")
                .build();

        Brand fentyBeauty = Brand.builder()
                .name("Fenty Beauty")
                .foundedYear(2017)
                .country("United States")
                .build();

        brands.add(kikoMilano);
        brands.add(inglot);
        brands.add(rareBeauty);
        brands.add(fentyBeauty);

        return brands;
    }

    public static List<Cosmetic> createCosmetics(){
        List<Cosmetic> cosmetics = new ArrayList<>();

        Cosmetic doubleTouch = Cosmetic.builder()
                .name("Unlimited Double Touch")
                .price(60.00)
                .volume(6)
                .build();

        Cosmetic hydraLipgloss = Cosmetic.builder()
                .name("3D Hydra Lipgloss")
                .price(50.00)
                .volume(6)
                .build();

        Cosmetic eyelinerGel = Cosmetic.builder()
                .name("AMC Eyeliner Gel")
                .price(45.00)
                .volume(5)
                .build();

        Cosmetic duraline = Cosmetic.builder()
                .name("Duraline")
                .price(40.00)
                .volume(9)
                .build();

        Cosmetic creamyLine = Cosmetic.builder()
                .name("Creamy Line Eye Pencil")
                .price(60.00)
                .volume(1)
                .build();

        Cosmetic liquidBlush = Cosmetic.builder()
                .name("Soft Pinch Liquid Blush")
                .price(120.00)
                .volume(7)
                .build();

        Cosmetic lightHighlighter = Cosmetic.builder()
                .name("Positive Light Highlighter")
                .price(130.00)
                .volume(2)
                .build();

        Cosmetic lipButter = Cosmetic.builder()
                .name("Find Comfort Lip Butter")
                .price(95.00)
                .volume(4)
                .build();

        Cosmetic glossBomb = Cosmetic.builder()
                .name("Gloss Bomb")
                .price(110.00)
                .volume(2)
                .build();

        Cosmetic blurringSkinTint = Cosmetic.builder()
                .name("Eaze Drop Blurring Skin Tint")
                .price(160.00)
                .volume(32)
                .build();

        Cosmetic youMist = Cosmetic.builder()
                .name("You Mist")
                .price(135.00)
                .volume(100)
                .build();

        cosmetics.add(doubleTouch);
        cosmetics.add(hydraLipgloss);
        cosmetics.add(eyelinerGel);
        cosmetics.add(duraline);
        cosmetics.add(creamyLine);
        cosmetics.add(liquidBlush);
        cosmetics.add(lightHighlighter);
        cosmetics.add(lipButter);
        cosmetics.add(glossBomb);
        cosmetics.add(blurringSkinTint);
        cosmetics.add(youMist);

        return cosmetics;
    }

    public static List<Cosmetic> addBrandsToCosmetics(List<Cosmetic> cosmetics, List<Brand> brands){
        brands.get(0).addCosmetic(cosmetics.get(0));
        brands.get(0).addCosmetic(cosmetics.get(1));

        brands.get(1).addCosmetic(cosmetics.get(2));
        brands.get(1).addCosmetic(cosmetics.get(3));
        brands.get(1).addCosmetic(cosmetics.get(4));

        brands.get(2).addCosmetic(cosmetics.get(5));
        brands.get(2).addCosmetic(cosmetics.get(6));
        brands.get(2).addCosmetic(cosmetics.get(7));

        brands.get(3).addCosmetic(cosmetics.get(8));
        brands.get(3).addCosmetic(cosmetics.get(9));
        brands.get(3).addCosmetic(cosmetics.get(10));

        return cosmetics;
    }

}