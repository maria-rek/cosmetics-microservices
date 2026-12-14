package io.github.mariarek.cosmetics.brand.mapper;

import io.github.mariarek.cosmetics.brand.dto.GetBrandResponse;
import io.github.mariarek.cosmetics.brand.dto.GetBrandsResponse;
import io.github.mariarek.cosmetics.brand.dto.PutBrandRequest;
import io.github.mariarek.cosmetics.brand.entity.Brand;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Component
public class BrandDtoMapper {
    public GetBrandResponse toResponse(Brand brand) {
        return new GetBrandResponse(brand.getId(),
                                    brand.getName(),
                                    brand.getFoundedYear(),
                                    brand.getCountry());
    }

    public GetBrandsResponse toListResponse(List<Brand> brandsList) {
        List<GetBrandsResponse.Brand> brands = new ArrayList<>();
        for (Brand brand : brandsList) {
            brands.add(new GetBrandsResponse.Brand(brand.getId(), brand.getName()));
        }
        return new GetBrandsResponse(brands);
    }

    public Brand toEntity(UUID id, PutBrandRequest putBrandRequest) {
        return Brand.builder()
                .id(id)
                .name(putBrandRequest.name())
                .foundedYear(putBrandRequest.foundedYear().getValue())
                .country(putBrandRequest.country())
                .build();
    }
}
