package io.github.mariarek.cosmetics.brand.dto;

import io.github.mariarek.cosmetics.brand.entity.Brand;

import java.util.List;
import java.util.UUID;

public record GetBrandsResponse(List<Brand> brands) {
    public record Brand(UUID id, String name) { }
}
