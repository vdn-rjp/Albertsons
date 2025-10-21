package com.example.mec030.service;

import com.example.mec030.model.USItemChange;
import com.example.mec030.repository.USItemChangeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class USItemChangeService {
    private final USItemChangeRepository usItemChangeRepository;

    @Autowired
    public USItemChangeService(USItemChangeRepository usItemChangeRepository) {
        this.usItemChangeRepository = usItemChangeRepository;
    }

    public List<USItemChange> getAll() {
        return usItemChangeRepository.findAll();
    }

    public List<USItemChange> getByCic(String cic) {
        return usItemChangeRepository.findByCic(cic);
    }

    public USItemChange create(USItemChange usItemChange) {
        return usItemChangeRepository.save(usItemChange);
    }

    public void delete(String id) {
        usItemChangeRepository.deleteById(id);
    }
} 