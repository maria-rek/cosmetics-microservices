package io.github.mariarek.cosmetics.brand.mapper;

import io.github.mariarek.cosmetics.brand.dto.PutBrandRequest;
import io.github.mariarek.cosmetics.brand.entity.Brand;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class BrandDtoMapper {
    public Brand toEntity(UUID id, PutBrandRequest putBrandRequest) {
        return Brand.builder()
                .id(id)
                .name(putBrandRequest.name())
                .build();
    }
}
