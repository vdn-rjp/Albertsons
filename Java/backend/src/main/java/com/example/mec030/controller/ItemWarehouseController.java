package com.example.mec030.controller;

import com.example.mec030.model.ItemWarehouse;
import com.example.mec030.service.ItemWarehouseService;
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
@RequestMapping("/api/itemwarehouses")
public class ItemWarehouseController {
    private final ItemWarehouseService itemWarehouseService;

    @Autowired
    public ItemWarehouseController(ItemWarehouseService itemWarehouseService) {
        this.itemWarehouseService = itemWarehouseService;
    }

    @GetMapping
    public List<ItemWarehouse> getAllWarehouses() {
        return itemWarehouseService.getAllWarehouses();
    }

    @GetMapping("/item/{cic}")
    public List<ItemWarehouse> getWarehousesByCic(@PathVariable String cic) {
        return itemWarehouseService.getWarehousesByCic(cic);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemWarehouse> getWarehouseById(@PathVariable String id) {
        return itemWarehouseService.getWarehouseById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createWarehouse(@Valid @RequestBody ItemWarehouse warehouse) {
        try {
            ItemWarehouse created = itemWarehouseService.createWarehouse(warehouse);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateWarehouse(@PathVariable String id, @Valid @RequestBody ItemWarehouse warehouse) {
        try {
            ItemWarehouse updated = itemWarehouseService.updateWarehouse(id, warehouse);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteWarehouse(@PathVariable String id) {
        itemWarehouseService.deleteWarehouse(id);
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