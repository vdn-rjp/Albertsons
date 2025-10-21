package com.example.mec030.service;

import com.example.mec030.model.SCOPChange;
import com.example.mec030.repository.SCOPChangeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SCOPChangeService {
    private final SCOPChangeRepository scopChangeRepository;

    @Autowired
    public SCOPChangeService(SCOPChangeRepository scopChangeRepository) {
        this.scopChangeRepository = scopChangeRepository;
    }

    public List<SCOPChange> getAll() {
        return scopChangeRepository.findAll();
    }

    public List<SCOPChange> getByCic(String cic) {
        return scopChangeRepository.findByCic(cic);
    }

    public SCOPChange create(SCOPChange scopChange) {
        return scopChangeRepository.save(scopChange);
    }

    public void delete(String id) {
        scopChangeRepository.deleteById(id);
    }
} 