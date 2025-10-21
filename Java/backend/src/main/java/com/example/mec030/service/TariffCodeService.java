package com.example.mec030.service;

import com.example.mec030.model.TariffCode;
import com.example.mec030.repository.TariffCodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.dao.DuplicateKeyException;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Service
public class TariffCodeService {
    private final TariffCodeRepository tariffCodeRepository;

    @Autowired
    public TariffCodeService(TariffCodeRepository tariffCodeRepository) {
        this.tariffCodeRepository = tariffCodeRepository;
    }

    public List<TariffCode> getAllTariffCodes() {
        return tariffCodeRepository.findAll();
    }

    public Optional<TariffCode> getTariffCodeByCode(String code) {
        return tariffCodeRepository.findByCode(code);
    }

    public TariffCode createTariffCode(@Valid TariffCode code) {
        if (tariffCodeRepository.existsByCode(code.getCode())) {
            throw new DuplicateKeyException("Tariff code already exists");
        }
        return tariffCodeRepository.save(code);
    }

    public TariffCode updateTariffCode(String code, @Valid TariffCode updatedCode) {
        TariffCode existing = tariffCodeRepository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("Tariff code not found"));
        updatedCode.setId(existing.getId());
        return tariffCodeRepository.save(updatedCode);
    }

    public void deleteTariffCode(String code) {
        TariffCode existing = tariffCodeRepository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("Tariff code not found"));
        tariffCodeRepository.deleteById(existing.getId());
    }
} 