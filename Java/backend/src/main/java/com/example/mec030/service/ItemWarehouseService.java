package com.example.mec030.service;

import com.example.mec030.model.ItemWarehouse;
import com.example.mec030.repository.ItemWarehouseRepository;
import com.example.mec030.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.dao.DuplicateKeyException;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Service
public class ItemWarehouseService {
    private final ItemWarehouseRepository itemWarehouseRepository;
    private final ItemRepository itemRepository;

    @Autowired
    public ItemWarehouseService(ItemWarehouseRepository itemWarehouseRepository, ItemRepository itemRepository) {
        this.itemWarehouseRepository = itemWarehouseRepository;
        this.itemRepository = itemRepository;
    }

    public List<ItemWarehouse> getAllWarehouses() {
        return itemWarehouseRepository.findAll();
    }

    public List<ItemWarehouse> getWarehousesByCic(String cic) {
        return itemWarehouseRepository.findByCic(cic);
    }

    public Optional<ItemWarehouse> getWarehouseById(String id) {
        return itemWarehouseRepository.findById(id);
    }

    public ItemWarehouse createWarehouse(@Valid ItemWarehouse warehouse) {
        if (!itemRepository.existsByCic(warehouse.getCic())) {
            throw new IllegalArgumentException("Referenced Item CIC does not exist");
        }
        return itemWarehouseRepository.save(warehouse);
    }

    public ItemWarehouse updateWarehouse(String id, @Valid ItemWarehouse updatedWarehouse) {
        ItemWarehouse existing = itemWarehouseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ItemWarehouse not found"));
        if (!itemRepository.existsByCic(updatedWarehouse.getCic())) {
            throw new IllegalArgumentException("Referenced Item CIC does not exist");
        }
        updatedWarehouse.setId(existing.getId());
        return itemWarehouseRepository.save(updatedWarehouse);
    }

    public void deleteWarehouse(String id) {
        itemWarehouseRepository.deleteById(id);
    }
} 