package com.example.mec030.service;

import com.example.mec030.model.EthnicType;
import com.example.mec030.repository.EthnicTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.dao.DuplicateKeyException;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Service
public class EthnicTypeService {
    private final EthnicTypeRepository ethnicTypeRepository;

    @Autowired
    public EthnicTypeService(EthnicTypeRepository ethnicTypeRepository) {
        this.ethnicTypeRepository = ethnicTypeRepository;
    }

    public List<EthnicType> getAllEthnicTypes() {
        return ethnicTypeRepository.findAll();
    }

    public Optional<EthnicType> getEthnicTypeByCode(String code) {
        return ethnicTypeRepository.findByCode(code);
    }

    public EthnicType createEthnicType(@Valid EthnicType code) {
        if (ethnicTypeRepository.existsByCode(code.getCode())) {
            throw new DuplicateKeyException("Ethnic type code already exists");
        }
        return ethnicTypeRepository.save(code);
    }

    public EthnicType updateEthnicType(String code, @Valid EthnicType updatedCode) {
        EthnicType existing = ethnicTypeRepository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("Ethnic type code not found"));
        updatedCode.setId(existing.getId());
        return ethnicTypeRepository.save(updatedCode);
    }

    public void deleteEthnicType(String code) {
        EthnicType existing = ethnicTypeRepository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("Ethnic type code not found"));
        ethnicTypeRepository.deleteById(existing.getId());
    }
} 