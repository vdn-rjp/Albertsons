package com.example.mec030.service;

import com.example.mec030.model.PackagingType;
import com.example.mec030.repository.PackagingTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.dao.DuplicateKeyException;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Service
public class PackagingTypeService {
    private final PackagingTypeRepository packagingTypeRepository;

    @Autowired
    public PackagingTypeService(PackagingTypeRepository packagingTypeRepository) {
        this.packagingTypeRepository = packagingTypeRepository;
    }

    public List<PackagingType> getAllPackagingTypes() {
        return packagingTypeRepository.findAll();
    }

    public Optional<PackagingType> getPackagingTypeByCode(String code) {
        return packagingTypeRepository.findByCode(code);
    }

    public PackagingType createPackagingType(@Valid PackagingType code) {
        if (packagingTypeRepository.existsByCode(code.getCode())) {
            throw new DuplicateKeyException("Packaging type code already exists");
        }
        return packagingTypeRepository.save(code);
    }

    public PackagingType updatePackagingType(String code, @Valid PackagingType updatedCode) {
        PackagingType existing = packagingTypeRepository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("Packaging type code not found"));
        updatedCode.setId(existing.getId());
        return packagingTypeRepository.save(updatedCode);
    }

    public void deletePackagingType(String code) {
        PackagingType existing = packagingTypeRepository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("Packaging type code not found"));
        packagingTypeRepository.deleteById(existing.getId());
    }
} 