package io.github.mariarek.cosmetics.cosmetic.controller;

import io.github.mariarek.cosmetics.brand.entity.Brand;
import io.github.mariarek.cosmetics.brand.service.BrandService;
import io.github.mariarek.cosmetics.cosmetic.mapper.CosmeticDtoMapper;
import io.github.mariarek.cosmetics.cosmetic.service.CosmeticService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CosmeticController.class)
@Import(CosmeticDtoMapper.class)
class CosmeticControllerTest {

    private static final UUID BRAND_ID = UUID.fromString("5c8e4e1f-1b6a-4f7e-9a51-2a6f1c0d3b11");
    private static final UUID COSMETIC_ID = UUID.fromString("9d2f7a3c-4e8b-4c1d-8f6a-0b3e5d7c9a22");

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CosmeticService cosmeticService;

    @MockitoBean
    private BrandService brandService;

    @Test
    void cosmeticsOfMissingBrandReturnNotFound() throws Exception {
        when(cosmeticService.findCosmeticsByBrandId(BRAND_ID)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/brands/{brandId}/cosmetics", BRAND_ID))
                .andExpect(status().isNotFound());
    }

    @Test
    void brandWithoutCosmeticsReturnsEmptyList() throws Exception {
        when(cosmeticService.findCosmeticsByBrandId(BRAND_ID)).thenReturn(Optional.of(List.of()));

        mockMvc.perform(get("/api/brands/{brandId}/cosmetics", BRAND_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cosmetics").isEmpty());
    }

    @Test
    void putSavesCosmeticWithExactPrice() throws Exception {
        Brand brand = Brand.builder().id(BRAND_ID).name("Dior").build();
        when(brandService.findById(BRAND_ID)).thenReturn(Optional.of(brand));

        mockMvc.perform(put("/api/brands/{brandId}/cosmetics/{cosmeticId}", BRAND_ID, COSMETIC_ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "Sauvage", "price": 12.50, "volume": 100}
                                """))
                .andExpect(status().isNoContent());

        verify(cosmeticService).addCosmetic(argThat(cosmetic -> cosmetic.getId().equals(COSMETIC_ID)
                && cosmetic.getPrice().compareTo(new BigDecimal("12.50")) == 0
                && cosmetic.getBrand() == brand));
    }

    @Test
    void putRejectsNegativePrice() throws Exception {
        mockMvc.perform(put("/api/brands/{brandId}/cosmetics/{cosmeticId}", BRAND_ID, COSMETIC_ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "Sauvage", "price": -1, "volume": 100}
                                """))
                .andExpect(status().isBadRequest());

        verify(cosmeticService, never()).addCosmetic(any());
    }

    @Test
    void putRejectsMissingPrice() throws Exception {
        mockMvc.perform(put("/api/brands/{brandId}/cosmetics/{cosmeticId}", BRAND_ID, COSMETIC_ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "Sauvage", "volume": 100}
                                """))
                .andExpect(status().isBadRequest());

        verify(cosmeticService, never()).addCosmetic(any());
    }

    @Test
    void putToMissingBrandReturnsNotFound() throws Exception {
        when(brandService.findById(BRAND_ID)).thenReturn(Optional.empty());

        mockMvc.perform(put("/api/brands/{brandId}/cosmetics/{cosmeticId}", BRAND_ID, COSMETIC_ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "Sauvage", "price": 12.50, "volume": 100}
                                """))
                .andExpect(status().isNotFound());

        verify(cosmeticService, never()).addCosmetic(any());
    }
}
