package org.example;

import org.example.brand.entity.Brand;
import org.example.cosmetic.entity.Cosmetic;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Data {
    public static List<Brand> createBrands(){
        List<Brand> brands = new ArrayList<>();

        Brand kikoMilano = Brand.builder()
                .id(UUID.fromString("df2a65ea-3e73-42c6-b2f6-dc7fd082ae01"))
                .name("Kiko Milano")
                .foundedYear(1997)
                .country("Italy")
                .build();

        Brand inglot = Brand.builder()
                .id(UUID.fromString("d429cad9-6073-4b6d-9aed-07a67450f415"))
                .name("Inglot")
                .foundedYear(1983)
                .country("Poland")
                .build();

        Brand rareBeauty = Brand.builder()
                .id(UUID.fromString("8f92aaee-09c0-43b7-a24f-9a0d175b8501"))
                .name("Rare Beauty")
                .foundedYear(2020)
                .country("United States")
                .build();

        Brand fentyBeauty = Brand.builder()
                .id(UUID.fromString("db73b192-140a-4150-b162-ea26017c3c37"))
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
                .id(UUID.fromString("528a7286-7e17-458c-98bb-4bc211fbfc90"))
                .name("Unlimited Double Touch")
                .price(60.00)
                .volume(6)
                .build();

        Cosmetic hydraLipgloss = Cosmetic.builder()
                .id(UUID.fromString("4cbc0162-19bf-4479-b449-6869f8acb5d4"))
                .name("3D Hydra Lipgloss")
                .price(50.00)
                .volume(6)
                .build();

        Cosmetic eyelinerGel = Cosmetic.builder()
                .id(UUID.fromString("12ee59be-3453-4043-8264-284a1cf48567"))
                .name("AMC Eyeliner Gel")
                .price(45.00)
                .volume(5)
                .build();

        Cosmetic duraline = Cosmetic.builder()
                .id(UUID.fromString("59e74675-2253-4443-945d-8d3f27588cde"))
                .name("Duraline")
                .price(40.00)
                .volume(9)
                .build();

        Cosmetic creamyLine = Cosmetic.builder()
                .id(UUID.fromString("b17b2fb3-8877-4cdb-ae05-5cbdc7a472cc"))
                .name("Creamy Line Eye Pencil")
                .price(60.00)
                .volume(1)
                .build();

        Cosmetic liquidBlush = Cosmetic.builder()
                .id(UUID.fromString("ebe4e72f-298d-42c6-ac73-19fb7551bf20"))
                .name("Soft Pinch Liquid Blush")
                .price(120.00)
                .volume(7)
                .build();

        Cosmetic lightHighlighter = Cosmetic.builder()
                .id(UUID.fromString("a4cd407b-ca81-45de-bdd3-f121e5a6a2aa"))
                .name("Positive Light Highlighter")
                .price(130.00)
                .volume(2)
                .build();

        Cosmetic lipButter = Cosmetic.builder()
                .id(UUID.fromString("cad79f0d-53e2-42fd-903e-54740666157e"))
                .name("Find Comfort Lip Butter")
                .price(95.00)
                .volume(4)
                .build();

        Cosmetic glossBomb = Cosmetic.builder()
                .id(UUID.fromString("25904751-b6b0-4030-ba28-95fd341ed310"))
                .name("Gloss Bomb")
                .price(110.00)
                .volume(2)
                .build();

        Cosmetic blurringSkinTint = Cosmetic.builder()
                .id(UUID.fromString("63094be7-1242-463e-97bd-473db2e7ae82"))
                .name("Eaze Drop Blurring Skin Tint")
                .price(160.00)
                .volume(32)
                .build();

        Cosmetic youMist = Cosmetic.builder()
                .id(UUID.fromString("03df8e7e-8d4e-41aa-b6f6-a247b033c1f4"))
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