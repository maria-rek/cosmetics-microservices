package io.github.mariarek.cosmetics.brand.controller;

import io.github.mariarek.cosmetics.brand.entity.Brand;
import io.github.mariarek.cosmetics.brand.event.BrandEventRestRepository;
import io.github.mariarek.cosmetics.brand.mapper.BrandDtoMapper;
import io.github.mariarek.cosmetics.brand.service.BrandService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.server.ResponseStatusException;

import java.time.Year;
import java.util.Optional;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BrandController.class)
@Import(BrandDtoMapper.class)
class BrandControllerTest {

    private static final UUID ID = UUID.fromString("5c8e4e1f-1b6a-4f7e-9a51-2a6f1c0d3b11");

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BrandService brandService;

    @MockitoBean
    private BrandEventRestRepository brandEventRestRepository;

    @Test
    void getReturnsBrand() throws Exception {
        Brand brand = Brand.builder().id(ID).name("Dior").foundedYear(1946).country("France").build();
        when(brandService.findById(ID)).thenReturn(Optional.of(brand));

        mockMvc.perform(get("/api/brands/{id}", ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Dior"))
                .andExpect(jsonPath("$.foundedYear").value(1946));
    }

    @Test
    void putSavesBrandAndNotifiesCosmeticService() throws Exception {
        mockMvc.perform(put("/api/brands/{id}", ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "Dior", "foundedYear": 1946, "country": "France"}
                                """))
                .andExpect(status().isNoContent());

        verify(brandEventRestRepository).brandCreated(ID, "Dior");
        verify(brandService).save(argThat(brand -> brand.getId().equals(ID) && brand.getFoundedYear() == 1946));
    }

    @Test
    void putRejectsFoundedYearInTheFuture() throws Exception {
        int nextYear = Year.now().getValue() + 1;

        mockMvc.perform(put("/api/brands/{id}", ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "Dior", "foundedYear": %d, "country": "France"}
                                """.formatted(nextYear)))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(brandService, brandEventRestRepository);
    }

    @Test
    void putRejectsMissingName() throws Exception {
        mockMvc.perform(put("/api/brands/{id}", ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"foundedYear": 1946, "country": "France"}
                                """))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(brandService, brandEventRestRepository);
    }

    @Test
    void putDoesNotSaveBrandWhenCosmeticServiceIsUnavailable() throws Exception {
        doThrow(new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE))
                .when(brandEventRestRepository).brandCreated(eq(ID), any());

        mockMvc.perform(put("/api/brands/{id}", ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "Dior", "foundedYear": 1946, "country": "France"}
                                """))
                .andExpect(status().isServiceUnavailable());

        verify(brandService, never()).save(any());
    }

    @Test
    void deleteReturnsNotFoundForMissingBrand() throws Exception {
        when(brandService.findById(ID)).thenReturn(Optional.empty());

        mockMvc.perform(delete("/api/brands/{id}", ID))
                .andExpect(status().isNotFound());

        verifyNoInteractions(brandEventRestRepository);
        verify(brandService, never()).delete(any());
    }
}
