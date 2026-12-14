package io.github.mariarek.cosmetics.brand.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.Year;

public record PutBrandRequest(
        @NotBlank String name,
        @NotNull @PastOrPresent Year foundedYear,
        @NotBlank String country) {
}
