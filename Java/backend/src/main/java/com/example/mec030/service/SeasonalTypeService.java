package com.example.mec030.service;

import com.example.mec030.model.SeasonalType;
import com.example.mec030.repository.SeasonalTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.dao.DuplicateKeyException;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Service
public class SeasonalTypeService {
    private final SeasonalTypeRepository seasonalTypeRepository;

    @Autowired
    public SeasonalTypeService(SeasonalTypeRepository seasonalTypeRepository) {
        this.seasonalTypeRepository = seasonalTypeRepository;
    }

    public List<SeasonalType> getAllSeasonalTypes() {
        return seasonalTypeRepository.findAll();
    }

    public Optional<SeasonalType> getSeasonalTypeByCode(String code) {
        return seasonalTypeRepository.findByCode(code);
    }

    public SeasonalType createSeasonalType(@Valid SeasonalType code) {
        if (seasonalTypeRepository.existsByCode(code.getCode())) {
            throw new DuplicateKeyException("Seasonal type code already exists");
        }
        return seasonalTypeRepository.save(code);
    }

    public SeasonalType updateSeasonalType(String code, @Valid SeasonalType updatedCode) {
        SeasonalType existing = seasonalTypeRepository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("Seasonal type code not found"));
        updatedCode.setId(existing.getId());
        return seasonalTypeRepository.save(updatedCode);
    }

    public void deleteSeasonalType(String code) {
        SeasonalType existing = seasonalTypeRepository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("Seasonal type code not found"));
        seasonalTypeRepository.deleteById(existing.getId());
    }
} 