package io.github.mariarek.cosmetics.brand.controller;

import io.github.mariarek.cosmetics.brand.dto.GetBrandResponse;
import io.github.mariarek.cosmetics.brand.dto.GetBrandsResponse;
import io.github.mariarek.cosmetics.brand.dto.PutBrandRequest;
import io.github.mariarek.cosmetics.brand.entity.Brand;
import io.github.mariarek.cosmetics.brand.event.BrandEventRestRepository;
import io.github.mariarek.cosmetics.brand.mapper.BrandDtoMapper;
import io.github.mariarek.cosmetics.brand.service.BrandService;
import jakarta.validation.Valid;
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

import java.util.UUID;

@RestController
@RequestMapping("/api/brands")
public class BrandController {

    private final BrandService brandService;
    private final BrandDtoMapper brandDtoMapper;
    private final BrandEventRestRepository brandEventRestRepository;

    public BrandController(
            BrandService brandService,
            BrandDtoMapper brandDtoMapper,
            BrandEventRestRepository brandEventRestRepository) {
        this.brandService = brandService;
        this.brandDtoMapper = brandDtoMapper;
        this.brandEventRestRepository = brandEventRestRepository;
    }

    @GetMapping
    public GetBrandsResponse getAllBrands() {
        return brandDtoMapper.toListResponse(brandService.findAll());
    }

    @GetMapping("/{id}")
    public GetBrandResponse getBrandById(@PathVariable UUID id) {
        return brandDtoMapper.toResponse(findBrand(id));
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void addBrand(@PathVariable UUID id, @Valid @RequestBody PutBrandRequest request) {
        brandEventRestRepository.brandCreated(id, request.name());
        brandService.save(brandDtoMapper.toEntity(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeBrand(@PathVariable UUID id) {
        Brand brand = findBrand(id);
        brandEventRestRepository.brandDeleted(id);
        brandService.delete(brand);
    }

    private Brand findBrand(UUID id) {
        return brandService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Brand not found"));
    }
}
