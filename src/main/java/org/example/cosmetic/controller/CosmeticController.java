package org.example.cosmetic.controller;

import jakarta.validation.Valid;
import org.example.brand.entity.Brand;
import org.example.brand.service.BrandService;
import org.example.cosmetic.dto.GetCosmeticResponse;
import org.example.cosmetic.dto.GetCosmeticsResponse;
import org.example.cosmetic.dto.PutCosmeticRequest;
import org.example.cosmetic.entity.Cosmetic;
import org.example.cosmetic.mapper.CosmeticDtoMapper;
import org.example.cosmetic.service.CosmeticService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class CosmeticController {
    private final CosmeticService cosmeticService;
    private final CosmeticDtoMapper cosmeticDtoMapper;
    private final BrandService brandService;

    public CosmeticController(CosmeticService cosmeticService, CosmeticDtoMapper cosmeticDtoMapper, BrandService brandService) {
        this.cosmeticService = cosmeticService;
        this.cosmeticDtoMapper = cosmeticDtoMapper;
        this.brandService = brandService;
    }

    @GetMapping("/cosmetics")
    public GetCosmeticsResponse getAllCosmetics(){
        return cosmeticDtoMapper.toListResponse(cosmeticService.findAll());
    }

    @GetMapping("/cosmetics/{id}")
    public GetCosmeticResponse getCosmeticById(@PathVariable UUID id){
        Optional<Cosmetic> cosmetic = cosmeticService.findCosmeticById(id);
        if(cosmetic.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cosmetic not found");
        }
        return cosmeticDtoMapper.toResponse(cosmetic.get());
    }

    @DeleteMapping("/cosmetics/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCosmeticById(@PathVariable UUID id){
        Optional<Cosmetic> cosmetic = cosmeticService.findCosmeticById(id);
        if(cosmetic.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cosmetic not found");
        }
        cosmeticService.deleteCosmetic(cosmetic.get());
    }

    @GetMapping("/brands/{brand_id}/cosmetics")
    public GetCosmeticsResponse getAllCosmeticsByBrand(@PathVariable UUID brand_id){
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
        Optional<Brand> brand_response = brandService.findById(brand_id);
        if(brand_response.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Brand not found");
        }

        Brand brand = brand_response.get();
        cosmeticService.addCosmetic(cosmeticDtoMapper.toEntity(cosmetic_id, request, brand));

    }
}
