package io.github.mariarek.cosmetics.brand.dto;

import jakarta.validation.constraints.NotBlank;

public record PutBrandRequest(@NotBlank String name) { }
