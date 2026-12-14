package io.github.mariarek.cosmetics.cosmetic.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record PutCosmeticRequest(
        @NotBlank String name,
        @NotNull @DecimalMin("0.00") @DecimalMax("1500.00") @Digits(integer = 8, fraction = 2) BigDecimal price,
        @NotNull @Min(0) @Max(2500) Integer volume) {
}
