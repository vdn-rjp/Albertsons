package com.example.mec030.service;

import com.example.mec030.model.UOM;
import com.example.mec030.repository.UOMRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.dao.DuplicateKeyException;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Service
public class UOMService {
    private final UOMRepository uomRepository;

    @Autowired
    public UOMService(UOMRepository uomRepository) {
        this.uomRepository = uomRepository;
    }

    public List<UOM> getAllUOMs() {
        return uomRepository.findAll();
    }

    public Optional<UOM> getUOMByCode(String code) {
        return uomRepository.findByCode(code);
    }

    public UOM createUOM(@Valid UOM uom) {
        if (uomRepository.existsByCode(uom.getCode())) {
            throw new DuplicateKeyException("UOM code already exists");
        }
        return uomRepository.save(uom);
    }

    public UOM updateUOM(String code, @Valid UOM updatedUOM) {
        UOM existing = uomRepository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("UOM code not found"));
        updatedUOM.setId(existing.getId());
        return uomRepository.save(updatedUOM);
    }

    public void deleteUOM(String code) {
        UOM existing = uomRepository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("UOM code not found"));
        uomRepository.deleteById(existing.getId());
    }
} 