package com.example.mec030.controller;

import com.example.mec030.model.ItemROG;
import com.example.mec030.service.ItemROGService;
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
@RequestMapping("/api/itemrogs")
public class ItemROGController {
    private final ItemROGService itemROGService;

    @Autowired
    public ItemROGController(ItemROGService itemROGService) {
        this.itemROGService = itemROGService;
    }

    @GetMapping
    public List<ItemROG> getAllROGs() {
        return itemROGService.getAllROGs();
    }

    @GetMapping("/item/{cic}")
    public List<ItemROG> getROGsByCic(@PathVariable String cic) {
        return itemROGService.getROGsByCic(cic);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemROG> getROGById(@PathVariable String id) {
        return itemROGService.getROGById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createROG(@Valid @RequestBody ItemROG rog) {
        try {
            ItemROG created = itemROGService.createROG(rog);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateROG(@PathVariable String id, @Valid @RequestBody ItemROG rog) {
        try {
            ItemROG updated = itemROGService.updateROG(id, rog);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteROG(@PathVariable String id) {
        itemROGService.deleteROG(id);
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