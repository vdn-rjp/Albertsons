package com.example.mec030.service;

import com.example.mec030.model.ItemAudit;
import com.example.mec030.repository.ItemAuditRepository;
import com.example.mec030.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Service
public class ItemAuditService {
    private final ItemAuditRepository itemAuditRepository;
    private final ItemRepository itemRepository;

    @Autowired
    public ItemAuditService(ItemAuditRepository itemAuditRepository, ItemRepository itemRepository) {
        this.itemAuditRepository = itemAuditRepository;
        this.itemRepository = itemRepository;
    }

    public List<ItemAudit> getAllAudits() {
        return itemAuditRepository.findAll();
    }

    public List<ItemAudit> getAuditsByCic(String cic) {
        return itemAuditRepository.findByCic(cic);
    }

    public Optional<ItemAudit> getAuditById(String id) {
        return itemAuditRepository.findById(id);
    }

    public ItemAudit createAudit(@Valid ItemAudit audit) {
        if (!itemRepository.existsByCic(audit.getCic())) {
            throw new IllegalArgumentException("Referenced Item CIC does not exist");
        }
        return itemAuditRepository.save(audit);
    }

    public void deleteAudit(String id) {
        itemAuditRepository.deleteById(id);
    }
} 