package com.example.mec030.service;

import com.example.mec030.model.TaxCode;
import com.example.mec030.repository.TaxCodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.dao.DuplicateKeyException;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Service
public class TaxCodeService {
    private final TaxCodeRepository taxCodeRepository;

    @Autowired
    public TaxCodeService(TaxCodeRepository taxCodeRepository) {
        this.taxCodeRepository = taxCodeRepository;
    }

    public List<TaxCode> getAllTaxCodes() {
        return taxCodeRepository.findAll();
    }

    public Optional<TaxCode> getTaxCodeByCode(String code) {
        return taxCodeRepository.findByCode(code);
    }

    public TaxCode createTaxCode(@Valid TaxCode taxCode) {
        if (taxCodeRepository.existsByCode(taxCode.getCode())) {
            throw new DuplicateKeyException("Tax code already exists");
        }
        return taxCodeRepository.save(taxCode);
    }

    public TaxCode updateTaxCode(String code, @Valid TaxCode updatedTaxCode) {
        TaxCode existing = taxCodeRepository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("Tax code not found"));
        updatedTaxCode.setId(existing.getId());
        return taxCodeRepository.save(updatedTaxCode);
    }

    public void deleteTaxCode(String code) {
        TaxCode existing = taxCodeRepository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("Tax code not found"));
        taxCodeRepository.deleteById(existing.getId());
    }
} 