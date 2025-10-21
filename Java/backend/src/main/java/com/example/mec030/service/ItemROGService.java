package com.example.mec030.service;

import com.example.mec030.model.ItemROG;
import com.example.mec030.repository.ItemROGRepository;
import com.example.mec030.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Service
public class ItemROGService {
    private final ItemROGRepository itemROGRepository;
    private final ItemRepository itemRepository;

    @Autowired
    public ItemROGService(ItemROGRepository itemROGRepository, ItemRepository itemRepository) {
        this.itemROGRepository = itemROGRepository;
        this.itemRepository = itemRepository;
    }

    public List<ItemROG> getAllROGs() {
        return itemROGRepository.findAll();
    }

    public List<ItemROG> getROGsByCic(String cic) {
        return itemROGRepository.findByCic(cic);
    }

    public Optional<ItemROG> getROGById(String id) {
        return itemROGRepository.findById(id);
    }

    public ItemROG createROG(@Valid ItemROG rog) {
        if (!itemRepository.existsByCic(rog.getCic())) {
            throw new IllegalArgumentException("Referenced Item CIC does not exist");
        }
        return itemROGRepository.save(rog);
    }

    public ItemROG updateROG(String id, @Valid ItemROG updatedROG) {
        ItemROG existing = itemROGRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ItemROG not found"));
        if (!itemRepository.existsByCic(updatedROG.getCic())) {
            throw new IllegalArgumentException("Referenced Item CIC does not exist");
        }
        updatedROG.setId(existing.getId());
        return itemROGRepository.save(updatedROG);
    }

    public void deleteROG(String id) {
        itemROGRepository.deleteById(id);
    }
} 