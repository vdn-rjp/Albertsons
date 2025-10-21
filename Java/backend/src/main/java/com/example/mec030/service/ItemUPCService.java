package com.example.mec030.service;

import com.example.mec030.model.ItemUPC;
import com.example.mec030.repository.ItemUPCRepository;
import com.example.mec030.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Service
public class ItemUPCService {
    private final ItemUPCRepository itemUPCRepository;
    private final ItemRepository itemRepository;

    @Autowired
    public ItemUPCService(ItemUPCRepository itemUPCRepository, ItemRepository itemRepository) {
        this.itemUPCRepository = itemUPCRepository;
        this.itemRepository = itemRepository;
    }

    public List<ItemUPC> getAllUPCs() {
        return itemUPCRepository.findAll();
    }

    public List<ItemUPC> getUPCsByCic(String cic) {
        return itemUPCRepository.findByCic(cic);
    }

    public List<ItemUPC> getUPCsByUpc(String upc) {
        return itemUPCRepository.findByUpc(upc);
    }

    public Optional<ItemUPC> getUPCById(String id) {
        return itemUPCRepository.findById(id);
    }

    public ItemUPC createUPC(@Valid ItemUPC upc) {
        if (!itemRepository.existsByCic(upc.getCic())) {
            throw new IllegalArgumentException("Referenced Item CIC does not exist");
        }
        return itemUPCRepository.save(upc);
    }

    public ItemUPC updateUPC(String id, @Valid ItemUPC updatedUPC) {
        ItemUPC existing = itemUPCRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ItemUPC not found"));
        if (!itemRepository.existsByCic(updatedUPC.getCic())) {
            throw new IllegalArgumentException("Referenced Item CIC does not exist");
        }
        updatedUPC.setId(existing.getId());
        return itemUPCRepository.save(updatedUPC);
    }

    public void deleteUPC(String id) {
        itemUPCRepository.deleteById(id);
    }

    public ItemUPC assignLacUpc(String cic, String upc, String description) {
        var itemOpt = itemRepository.findByCic(cic);
        if (itemOpt.isEmpty()) {
            throw new IllegalArgumentException("Item not found");
        }
        var item = itemOpt.get();
        if (!item.isDisplayItem()) {
            throw new IllegalArgumentException("LAC can only be assigned to displayer items");
        }
        // Check if LAC UPC already exists for this item
        var upcs = itemUPCRepository.findByCic(cic);
        if (upcs.stream().anyMatch(u -> "LAC".equals(u.getType()) && u.getUpc().equals(upc))) {
            throw new IllegalArgumentException("This LAC UPC is already assigned to the item");
        }
        ItemUPC lacUpc = ItemUPC.builder()
                .cic(cic)
                .upc(upc)
                .status("V")
                .description(description)
                .type("LAC")
                .build();
        return itemUPCRepository.save(lacUpc);
    }
} 