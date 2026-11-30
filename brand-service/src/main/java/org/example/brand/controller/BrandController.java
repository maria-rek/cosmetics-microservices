package org.example.brand.controller;

import jakarta.validation.Valid;
import org.example.brand.dto.GetBrandResponse;
import org.example.brand.dto.GetBrandsResponse;
import org.example.brand.dto.PutBrandRequest;
import org.example.brand.entity.Brand;
import org.example.brand.event.BrandEventRestRepository;
import org.example.brand.mapper.BrandDtoMapper;
import org.example.brand.service.BrandService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/brands")
public class BrandController {
    private final BrandService brandService;
    private final BrandDtoMapper brandDtoMapper;
    private final BrandEventRestRepository brandEventRestRepository;

    public BrandController(BrandService brandService, BrandDtoMapper brandDtoMapper, BrandEventRestRepository brandEventRestRepository) {
        this.brandService = brandService;
        this.brandDtoMapper = brandDtoMapper;
        this.brandEventRestRepository = brandEventRestRepository;
    }

    @GetMapping("")
    public GetBrandsResponse getAllBrands(){
        return brandDtoMapper.toListResponse(brandService.findAll());
    }

    @GetMapping("/{id}")
    public GetBrandResponse getBrandById(@PathVariable UUID id){
        Optional<Brand> brand = brandService.findById(id);
        if(brand.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Brand not found");
        }
        return brandDtoMapper.toResponse(brand.get());
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void addBrand(@PathVariable UUID id, @Valid @RequestBody PutBrandRequest request){
        brandEventRestRepository.brandCreated(id, request.name());
        brandService.save(brandDtoMapper.toEntity(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeBrand(@PathVariable UUID id){
        Optional<Brand> brand = brandService.findById(id);
        if(brand.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Brand not found");
        }
        brandEventRestRepository.brandDeleted(id);
        brandService.delete(brand.get());
    }
}
