package io.github.mariarek.cosmetics.brand.dto;

import java.util.UUID;

public record GetBrandResponse(UUID id, String name, int foundedYear, String country) { }
