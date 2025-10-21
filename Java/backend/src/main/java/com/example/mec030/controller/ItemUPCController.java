package com.example.mec030.controller;

import com.example.mec030.model.ItemUPC;
import com.example.mec030.service.ItemUPCService;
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
@RequestMapping("/api/itemupcs")
public class ItemUPCController {
    private final ItemUPCService itemUPCService;

    @Autowired
    public ItemUPCController(ItemUPCService itemUPCService) {
        this.itemUPCService = itemUPCService;
    }

    @GetMapping
    public List<ItemUPC> getAllUPCs() {
        return itemUPCService.getAllUPCs();
    }

    @GetMapping("/item/{cic}")
    public List<ItemUPC> getUPCsByCic(@PathVariable String cic) {
        return itemUPCService.getUPCsByCic(cic);
    }

    @GetMapping("/upc/{upc}")
    public List<ItemUPC> getUPCsByUpc(@PathVariable String upc) {
        return itemUPCService.getUPCsByUpc(upc);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemUPC> getUPCById(@PathVariable String id) {
        return itemUPCService.getUPCById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createUPC(@Valid @RequestBody ItemUPC upc) {
        try {
            ItemUPC created = itemUPCService.createUPC(upc);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUPC(@PathVariable String id, @Valid @RequestBody ItemUPC upc) {
        try {
            ItemUPC updated = itemUPCService.updateUPC(id, upc);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUPC(@PathVariable String id) {
        itemUPCService.deleteUPC(id);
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