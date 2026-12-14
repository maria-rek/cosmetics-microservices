package io.github.mariarek.cosmetics.cosmetic.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record GetCosmeticResponse(UUID id, String name, BigDecimal price, int volume, Brand brand) {
    public record Brand(UUID id, String name) {}
}
