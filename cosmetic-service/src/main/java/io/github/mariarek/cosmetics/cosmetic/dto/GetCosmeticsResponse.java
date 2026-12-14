package io.github.mariarek.cosmetics.cosmetic.dto;

import io.github.mariarek.cosmetics.cosmetic.entity.Cosmetic;

import java.util.List;
import java.util.UUID;

public record GetCosmeticsResponse(List<Cosmetic> cosmetics) {
    public record Cosmetic(UUID id, String name) {}
}
