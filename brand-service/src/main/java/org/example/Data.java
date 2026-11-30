package org.example;

import org.example.brand.entity.Brand;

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
}