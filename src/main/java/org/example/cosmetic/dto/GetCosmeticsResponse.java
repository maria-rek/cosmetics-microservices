package org.example.cosmetic.dto;

import org.example.cosmetic.entity.Cosmetic;

import java.util.List;
import java.util.UUID;

public record GetCosmeticsResponse(List<Cosmetic> cosmetics) {
    public record Cosmetic(UUID id, String name) {}
}
