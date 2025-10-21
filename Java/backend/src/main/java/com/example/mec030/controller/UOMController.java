package com.example.mec030.controller;

import com.example.mec030.model.UOM;
import com.example.mec030.service.UOMService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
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
@RequestMapping("/api/uoms")
public class UOMController {
    private final UOMService uomService;

    @Autowired
    public UOMController(UOMService uomService) {
        this.uomService = uomService;
    }

    @GetMapping
    public List<UOM> getAllUOMs() {
        return uomService.getAllUOMs();
    }

    @GetMapping("/{code}")
    public ResponseEntity<UOM> getUOMByCode(@PathVariable String code) {
        return uomService.getUOMByCode(code)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createUOM(@Valid @RequestBody UOM uom) {
        try {
            UOM created = uomService.createUOM(uom);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (DuplicateKeyException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    @PutMapping("/{code}")
    public ResponseEntity<?> updateUOM(@PathVariable String code, @Valid @RequestBody UOM uom) {
        try {
            UOM updated = uomService.updateUOM(code, uom);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<?> deleteUOM(@PathVariable String code) {
        try {
            uomService.deleteUOM(code);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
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