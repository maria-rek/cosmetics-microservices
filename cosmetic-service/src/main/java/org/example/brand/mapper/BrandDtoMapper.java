package org.example.brand.mapper;

import org.example.brand.dto.PutBrandRequest;
import org.example.brand.entity.Brand;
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
