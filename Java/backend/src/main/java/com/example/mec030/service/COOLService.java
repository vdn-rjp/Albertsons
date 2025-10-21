package com.example.mec030.service;

import com.example.mec030.model.COOL;
import com.example.mec030.repository.COOLRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.dao.DuplicateKeyException;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Service
public class COOLService {
    private final COOLRepository coolRepository;

    @Autowired
    public COOLService(COOLRepository coolRepository) {
        this.coolRepository = coolRepository;
    }

    public List<COOL> getAllCOOLs() {
        return coolRepository.findAll();
    }

    public Optional<COOL> getCOOLByCode(String code) {
        return coolRepository.findByCode(code);
    }

    public COOL createCOOL(@Valid COOL cool) {
        if (coolRepository.existsByCode(cool.getCode())) {
            throw new DuplicateKeyException("COOL code already exists");
        }
        return coolRepository.save(cool);
    }

    public COOL updateCOOL(String code, @Valid COOL updatedCOOL) {
        COOL existing = coolRepository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("COOL code not found"));
        updatedCOOL.setId(existing.getId());
        return coolRepository.save(updatedCOOL);
    }

    public void deleteCOOL(String code) {
        COOL existing = coolRepository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("COOL code not found"));
        coolRepository.deleteById(existing.getId());
    }
} 