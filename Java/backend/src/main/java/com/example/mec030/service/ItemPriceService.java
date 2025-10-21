package com.example.mec030.service;

import com.example.mec030.model.ItemPrice;
import com.example.mec030.repository.ItemPriceRepository;
import com.example.mec030.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.dao.DuplicateKeyException;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Service
public class ItemPriceService {
    private final ItemPriceRepository itemPriceRepository;
    private final ItemRepository itemRepository;

    @Autowired
    public ItemPriceService(ItemPriceRepository itemPriceRepository, ItemRepository itemRepository) {
        this.itemPriceRepository = itemPriceRepository;
        this.itemRepository = itemRepository;
    }

    public List<ItemPrice> getAllPrices() {
        return itemPriceRepository.findAll();
    }

    public List<ItemPrice> getPricesByCic(String cic) {
        return itemPriceRepository.findByCic(cic);
    }

    public Optional<ItemPrice> getPriceById(String id) {
        return itemPriceRepository.findById(id);
    }

    public ItemPrice createPrice(@Valid ItemPrice price) {
        if (!itemRepository.existsByCic(price.getCic())) {
            throw new IllegalArgumentException("Referenced Item CIC does not exist");
        }
        return itemPriceRepository.save(price);
    }

    public ItemPrice updatePrice(String id, @Valid ItemPrice updatedPrice) {
        ItemPrice existing = itemPriceRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ItemPrice not found"));
        if (!itemRepository.existsByCic(updatedPrice.getCic())) {
            throw new IllegalArgumentException("Referenced Item CIC does not exist");
        }
        updatedPrice.setId(existing.getId());
        return itemPriceRepository.save(updatedPrice);
    }

    public void deletePrice(String id) {
        itemPriceRepository.deleteById(id);
    }
} 