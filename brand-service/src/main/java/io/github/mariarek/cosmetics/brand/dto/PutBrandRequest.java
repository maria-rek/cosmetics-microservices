package io.github.mariarek.cosmetics.brand.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record PutBrandRequest(
        @NotBlank String name,
        @Min(0) @Max(2026) int foundedYear,
        @NotBlank String country) {
}
