package com.example.mec030.service;

import com.example.mec030.model.Brand;
import com.example.mec030.repository.BrandRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.dao.DuplicateKeyException;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Service
public class BrandService {
    private final BrandRepository brandRepository;

    @Autowired
    public BrandService(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    public List<Brand> getAllBrands() {
        return brandRepository.findAll();
    }

    public Optional<Brand> getBrandByCode(String brandCode) {
        return brandRepository.findByBrandCode(brandCode);
    }

    public Brand createBrand(@Valid Brand brand) {
        if (brandRepository.existsByBrandCode(brand.getBrandCode())) {
            throw new DuplicateKeyException("Brand code already exists");
        }
        return brandRepository.save(brand);
    }

    public Brand updateBrand(String brandCode, @Valid Brand updatedBrand) {
        Brand existing = brandRepository.findByBrandCode(brandCode)
                .orElseThrow(() -> new IllegalArgumentException("Brand not found"));
        updatedBrand.setId(existing.getId());
        return brandRepository.save(updatedBrand);
    }

    public void deleteBrand(String brandCode) {
        Brand existing = brandRepository.findByBrandCode(brandCode)
                .orElseThrow(() -> new IllegalArgumentException("Brand not found"));
        brandRepository.deleteById(existing.getId());
    }
} 