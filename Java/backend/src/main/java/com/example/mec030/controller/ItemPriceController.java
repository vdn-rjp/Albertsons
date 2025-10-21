package com.example.mec030.controller;

import com.example.mec030.model.ItemPrice;
import com.example.mec030.service.ItemPriceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/itemprices")
public class ItemPriceController {
    private final ItemPriceService itemPriceService;

    @Autowired
    public ItemPriceController(ItemPriceService itemPriceService) {
        this.itemPriceService = itemPriceService;
    }

    @GetMapping
    public List<ItemPrice> getAllPrices() {
        return itemPriceService.getAllPrices();
    }

    @GetMapping("/item/{cic}")
    public List<ItemPrice> getPricesByCic(@PathVariable String cic) {
        return itemPriceService.getPricesByCic(cic);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemPrice> getPriceById(@PathVariable String id) {
        return itemPriceService.getPriceById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createPrice(@Valid @RequestBody ItemPrice price) {
        try {
            ItemPrice created = itemPriceService.createPrice(price);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updatePrice(@PathVariable String id, @Valid @RequestBody ItemPrice price) {
        try {
            ItemPrice updated = itemPriceService.updatePrice(id, price);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePrice(@PathVariable String id) {
        itemPriceService.deletePrice(id);
        return ResponseEntity.noContent().build();
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, String> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return errors;
    }
} 