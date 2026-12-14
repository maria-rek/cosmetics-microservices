package io.github.mariarek.cosmetics.brand.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import io.github.mariarek.cosmetics.brand.dto.PutBrandRequest;
import io.github.mariarek.cosmetics.brand.entity.Brand;
import io.github.mariarek.cosmetics.brand.mapper.BrandDtoMapper;
import io.github.mariarek.cosmetics.brand.service.BrandService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/brands")
public class BrandController {
    private final BrandService brandService;
    private final BrandDtoMapper brandDtoMapper;
    private final String instanceId;

    public BrandController(BrandService brandService, BrandDtoMapper brandDtoMapper,
                           @Value("${spring.cloud.consul.discovery.instance-id:${spring.application.name}-${server.port}}") String instanceId) {
        this.brandService = brandService;
        this.brandDtoMapper = brandDtoMapper;
        this.instanceId = instanceId;
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void addBrand(@PathVariable UUID id, @Valid @RequestBody PutBrandRequest request){
        log.info("{}: PUT /api/brands/{}", instanceId, id);
        brandService.save(brandDtoMapper.toEntity(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeBrand(@PathVariable UUID id){
        log.info("{}: DELETE /api/brands/{}", instanceId, id);
        Optional<Brand> brand = brandService.findById(id);
        if(brand.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Brand not found");
        }
        brandService.delete(brand.get());
    }
}
