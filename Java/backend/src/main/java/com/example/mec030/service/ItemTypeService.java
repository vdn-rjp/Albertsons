package com.example.mec030.service;

import com.example.mec030.model.ItemType;
import com.example.mec030.repository.ItemTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.dao.DuplicateKeyException;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Service
public class ItemTypeService {
    private final ItemTypeRepository itemTypeRepository;

    @Autowired
    public ItemTypeService(ItemTypeRepository itemTypeRepository) {
        this.itemTypeRepository = itemTypeRepository;
    }

    public List<ItemType> getAllItemTypes() {
        return itemTypeRepository.findAll();
    }

    public Optional<ItemType> getItemTypeByCode(String itemType) {
        return itemTypeRepository.findByItemType(itemType);
    }

    public ItemType createItemType(@Valid ItemType itemType) {
        if (itemTypeRepository.existsByItemType(itemType.getItemType())) {
            throw new DuplicateKeyException("Item type code already exists");
        }
        return itemTypeRepository.save(itemType);
    }

    public ItemType updateItemType(String itemType, @Valid ItemType updatedItemType) {
        ItemType existing = itemTypeRepository.findByItemType(itemType)
                .orElseThrow(() -> new IllegalArgumentException("Item type not found"));
        updatedItemType.setId(existing.getId());
        return itemTypeRepository.save(updatedItemType);
    }

    public void deleteItemType(String itemType) {
        ItemType existing = itemTypeRepository.findByItemType(itemType)
                .orElseThrow(() -> new IllegalArgumentException("Item type not found"));
        itemTypeRepository.deleteById(existing.getId());
    }
} 