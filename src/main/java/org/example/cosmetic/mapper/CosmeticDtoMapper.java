package org.example.cosmetic.mapper;

import org.example.brand.entity.Brand;
import org.example.cosmetic.dto.GetCosmeticResponse;
import org.example.cosmetic.dto.GetCosmeticsResponse;
import org.example.cosmetic.dto.PutCosmeticRequest;
import org.example.cosmetic.entity.Cosmetic;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Component
public class CosmeticDtoMapper {
    public GetCosmeticResponse toResponse(Cosmetic cosmetic) {
        GetCosmeticResponse.Brand brand = null;
        if(cosmetic.getBrand() != null) {
            brand = new GetCosmeticResponse.Brand(cosmetic.getBrand().getId(),
                    cosmetic.getBrand().getName());
        }
        return new GetCosmeticResponse(
                cosmetic.getId(),
                cosmetic.getName(),
                cosmetic.getPrice(),
                cosmetic.getVolume(),
                brand
        );
    }

    public GetCosmeticsResponse toListResponse(List<Cosmetic> cosmeticList) {
        List<GetCosmeticsResponse.Cosmetic> cosmetics = new ArrayList<>();
        for (Cosmetic cosmetic : cosmeticList) {
            cosmetics.add(new GetCosmeticsResponse.Cosmetic(cosmetic.getId(), cosmetic.getName()));
        }
        return new GetCosmeticsResponse(cosmetics);
    }

    public Cosmetic toEntity(UUID id, PutCosmeticRequest putCosmeticRequest, Brand brand) {
        return Cosmetic.builder()
                .id(id)
                .name(putCosmeticRequest.name())
                .price(putCosmeticRequest.price())
                .volume(putCosmeticRequest.volume())
                .brand(brand)
                .build();
    }
}
