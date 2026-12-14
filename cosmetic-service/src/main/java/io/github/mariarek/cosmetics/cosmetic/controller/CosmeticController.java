package io.github.mariarek.cosmetics.cosmetic.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import io.github.mariarek.cosmetics.brand.entity.Brand;
import io.github.mariarek.cosmetics.brand.service.BrandService;
import io.github.mariarek.cosmetics.cosmetic.dto.GetCosmeticResponse;
import io.github.mariarek.cosmetics.cosmetic.dto.GetCosmeticsResponse;
import io.github.mariarek.cosmetics.cosmetic.dto.PutCosmeticRequest;
import io.github.mariarek.cosmetics.cosmetic.entity.Cosmetic;
import io.github.mariarek.cosmetics.cosmetic.mapper.CosmeticDtoMapper;
import io.github.mariarek.cosmetics.cosmetic.service.CosmeticService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api")
public class CosmeticController {
    private final CosmeticService cosmeticService;
    private final CosmeticDtoMapper cosmeticDtoMapper;
    private final BrandService brandService;
    private final String instanceId;

    public CosmeticController(CosmeticService cosmeticService, CosmeticDtoMapper cosmeticDtoMapper, BrandService brandService,
                              @Value("${spring.cloud.consul.discovery.instance-id:${spring.application.name}-${server.port}}") String instanceId) {
        this.cosmeticService = cosmeticService;
        this.cosmeticDtoMapper = cosmeticDtoMapper;
        this.brandService = brandService;
        this.instanceId = instanceId;
    }

    @GetMapping("/cosmetics")
    public GetCosmeticsResponse getAllCosmetics(){
        log.info("{}: GET /api/cosmetics", instanceId);
        return cosmeticDtoMapper.toListResponse(cosmeticService.findAll());
    }

    @GetMapping("/cosmetics/{id}")
    public GetCosmeticResponse getCosmeticById(@PathVariable UUID id){
        log.info("{}: GET /api/cosmetics/{}", instanceId, id);
        Optional<Cosmetic> cosmetic = cosmeticService.findCosmeticById(id);
        if(cosmetic.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cosmetic not found");
        }
        return cosmeticDtoMapper.toResponse(cosmetic.get());
    }

    @DeleteMapping("/cosmetics/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCosmeticById(@PathVariable UUID id){
        log.info("{}: DELETE /api/cosmetics/{}", instanceId, id);
        Optional<Cosmetic> cosmetic = cosmeticService.findCosmeticById(id);
        if(cosmetic.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cosmetic not found");
        }
        cosmeticService.deleteCosmetic(cosmetic.get());
    }

    @GetMapping("/brands/{brand_id}/cosmetics")
    public GetCosmeticsResponse getAllCosmeticsByBrand(@PathVariable UUID brand_id){
        log.info("{}: GET /api/brands/{}/cosmetics", instanceId, brand_id);
        Optional<List<Cosmetic>> cosmetics = cosmeticService.findCosmeticsByBrandId(brand_id);
        if(cosmetics.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Brand not found");
        }
        return cosmeticDtoMapper.toListResponse(cosmetics.get());
    }

    @PutMapping("/brands/{brand_id}/cosmetics/{cosmetic_id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void addCosmetic(
            @PathVariable UUID brand_id,
            @PathVariable UUID cosmetic_id,
            @Valid @RequestBody PutCosmeticRequest request){
        log.info("{}: PUT /api/brands/{}/cosmetics/{}", instanceId, brand_id, cosmetic_id);
        Optional<Brand> brand_response = brandService.findById(brand_id);
        if(brand_response.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Brand not found");
        }

        Brand brand = brand_response.get();
        cosmeticService.addCosmetic(cosmeticDtoMapper.toEntity(cosmetic_id, request, brand));

    }
}
