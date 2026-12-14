package io.github.mariarek.cosmetics.cosmetic.controller;

import io.github.mariarek.cosmetics.brand.entity.Brand;
import io.github.mariarek.cosmetics.brand.service.BrandService;
import io.github.mariarek.cosmetics.cosmetic.dto.GetCosmeticResponse;
import io.github.mariarek.cosmetics.cosmetic.dto.GetCosmeticsResponse;
import io.github.mariarek.cosmetics.cosmetic.dto.PutCosmeticRequest;
import io.github.mariarek.cosmetics.cosmetic.entity.Cosmetic;
import io.github.mariarek.cosmetics.cosmetic.mapper.CosmeticDtoMapper;
import io.github.mariarek.cosmetics.cosmetic.service.CosmeticService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api")
public class CosmeticController {

    private final CosmeticService cosmeticService;
    private final CosmeticDtoMapper cosmeticDtoMapper;
    private final BrandService brandService;
    private final String instanceId;

    public CosmeticController(
            CosmeticService cosmeticService,
            CosmeticDtoMapper cosmeticDtoMapper,
            BrandService brandService,
            @Value("${spring.cloud.consul.discovery.instance-id:${spring.application.name}-${server.port}}") String instanceId) {
        this.cosmeticService = cosmeticService;
        this.cosmeticDtoMapper = cosmeticDtoMapper;
        this.brandService = brandService;
        this.instanceId = instanceId;
    }

    @GetMapping("/cosmetics")
    public GetCosmeticsResponse getAllCosmetics() {
        log.info("{}: GET /api/cosmetics", instanceId);
        return cosmeticDtoMapper.toListResponse(cosmeticService.findAll());
    }

    @GetMapping("/cosmetics/{id}")
    public GetCosmeticResponse getCosmeticById(@PathVariable UUID id) {
        log.info("{}: GET /api/cosmetics/{}", instanceId, id);
        return cosmeticDtoMapper.toResponse(findCosmetic(id));
    }

    @DeleteMapping("/cosmetics/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCosmeticById(@PathVariable UUID id) {
        log.info("{}: DELETE /api/cosmetics/{}", instanceId, id);
        cosmeticService.deleteCosmetic(findCosmetic(id));
    }

    @GetMapping("/brands/{brandId}/cosmetics")
    public GetCosmeticsResponse getAllCosmeticsByBrand(@PathVariable UUID brandId) {
        log.info("{}: GET /api/brands/{}/cosmetics", instanceId, brandId);
        List<Cosmetic> cosmetics = cosmeticService.findCosmeticsByBrandId(brandId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Brand not found"));
        return cosmeticDtoMapper.toListResponse(cosmetics);
    }

    @PutMapping("/brands/{brandId}/cosmetics/{cosmeticId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void addCosmetic(
            @PathVariable UUID brandId,
            @PathVariable UUID cosmeticId,
            @Valid @RequestBody PutCosmeticRequest request) {
        log.info("{}: PUT /api/brands/{}/cosmetics/{}", instanceId, brandId, cosmeticId);
        Brand brand = brandService.findById(brandId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Brand not found"));
        cosmeticService.addCosmetic(cosmeticDtoMapper.toEntity(cosmeticId, request, brand));
    }

    private Cosmetic findCosmetic(UUID id) {
        return cosmeticService.findCosmeticById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cosmetic not found"));
    }
}
