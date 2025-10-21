package com.example.mec030.service;

import com.example.mec030.model.SMIC;
import com.example.mec030.repository.SMICRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Service
public class SMICService {
    private final SMICRepository smicRepository;

    @Autowired
    public SMICService(SMICRepository smicRepository) {
        this.smicRepository = smicRepository;
    }

    public List<SMIC> getAllSMICs() {
        return smicRepository.findAll();
    }

    public Optional<SMIC> getSMIC(String group, String category, String clazz, String sclass, String ssclass) {
        return smicRepository.findByGroupAndCategoryAndClazzAndSclassAndSsclass(group, category, clazz, sclass, ssclass);
    }

    public SMIC createSMIC(@Valid SMIC smic) {
        // No unique constraint, but you can add one if needed
        return smicRepository.save(smic);
    }

    public void deleteSMIC(String id) {
        smicRepository.deleteById(id);
    }
} 