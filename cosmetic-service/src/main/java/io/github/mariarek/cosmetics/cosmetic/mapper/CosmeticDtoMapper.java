package io.github.mariarek.cosmetics.cosmetic.mapper;

import io.github.mariarek.cosmetics.brand.entity.Brand;
import io.github.mariarek.cosmetics.cosmetic.dto.GetCosmeticResponse;
import io.github.mariarek.cosmetics.cosmetic.dto.GetCosmeticsResponse;
import io.github.mariarek.cosmetics.cosmetic.dto.PutCosmeticRequest;
import io.github.mariarek.cosmetics.cosmetic.entity.Cosmetic;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Component
public class CosmeticDtoMapper {
    public GetCosmeticResponse toResponse(Cosmetic cosmetic) {
        GetCosmeticResponse.Brand brand = null;
        if (cosmetic.getBrand() != null) {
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
