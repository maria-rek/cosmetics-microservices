package org.example.brand.dto;

import jakarta.validation.constraints.NotBlank;

public record PutBrandRequest(@NotBlank String name) { }
