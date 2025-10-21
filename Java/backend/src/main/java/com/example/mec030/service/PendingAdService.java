package com.example.mec030.service;

import com.example.mec030.model.PendingAd;
import com.example.mec030.repository.PendingAdRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PendingAdService {
    private final PendingAdRepository pendingAdRepository;

    @Autowired
    public PendingAdService(PendingAdRepository pendingAdRepository) {
        this.pendingAdRepository = pendingAdRepository;
    }

    public List<PendingAd> getAll() {
        return pendingAdRepository.findAll();
    }

    public List<PendingAd> getByCic(String cic) {
        return pendingAdRepository.findByCic(cic);
    }

    public PendingAd create(PendingAd pendingAd) {
        return pendingAdRepository.save(pendingAd);
    }

    public void delete(String id) {
        pendingAdRepository.deleteById(id);
    }
} 