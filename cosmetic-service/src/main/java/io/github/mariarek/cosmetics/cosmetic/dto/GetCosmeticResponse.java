package io.github.mariarek.cosmetics.cosmetic.dto;

import java.util.UUID;

public record GetCosmeticResponse(UUID id, String name, double price, int volume, Brand brand) {
    public record Brand(UUID id, String name) {}
}
