package org.example.brand.dto;

import org.example.brand.entity.Brand;

import java.util.List;
import java.util.UUID;

public record GetBrandsResponse(List<Brand> brands) {
    public record Brand(UUID id, String name) { }
}
