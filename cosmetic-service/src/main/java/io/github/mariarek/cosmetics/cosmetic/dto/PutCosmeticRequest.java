package io.github.mariarek.cosmetics.cosmetic.dto;

import jakarta.validation.constraints.*;

public record PutCosmeticRequest(
        @NotBlank String name,
        @DecimalMin("0.0") @DecimalMax("1500.0") double price,
        @Min(0) @Max(2500) int volume) {
}
