package com.example.mec030.service;

import com.example.mec030.model.PendingPrice;
import com.example.mec030.repository.PendingPriceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PendingPriceService {
    private final PendingPriceRepository pendingPriceRepository;

    @Autowired
    public PendingPriceService(PendingPriceRepository pendingPriceRepository) {
        this.pendingPriceRepository = pendingPriceRepository;
    }

    public List<PendingPrice> getAll() {
        return pendingPriceRepository.findAll();
    }

    public List<PendingPrice> getByCic(String cic) {
        return pendingPriceRepository.findByCic(cic);
    }

    public PendingPrice create(PendingPrice pendingPrice) {
        return pendingPriceRepository.save(pendingPrice);
    }

    public void delete(String id) {
        pendingPriceRepository.deleteById(id);
    }
} 