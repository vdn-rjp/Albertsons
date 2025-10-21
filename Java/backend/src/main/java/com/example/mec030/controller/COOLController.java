package com.example.mec030.controller;

import com.example.mec030.model.COOL;
import com.example.mec030.service.COOLService;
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
@RequestMapping("/api/cools")
public class COOLController {
    private final COOLService coolService;

    @Autowired
    public COOLController(COOLService coolService) {
        this.coolService = coolService;
    }

    @GetMapping
    public List<COOL> getAllCOOLs() {
        return coolService.getAllCOOLs();
    }

    @GetMapping("/{code}")
    public ResponseEntity<COOL> getCOOLByCode(@PathVariable String code) {
        return coolService.getCOOLByCode(code)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createCOOL(@Valid @RequestBody COOL cool) {
        try {
            COOL created = coolService.createCOOL(cool);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (DuplicateKeyException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    @PutMapping("/{code}")
    public ResponseEntity<?> updateCOOL(@PathVariable String code, @Valid @RequestBody COOL cool) {
        try {
            COOL updated = coolService.updateCOOL(code, cool);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<?> deleteCOOL(@PathVariable String code) {
        try {
            coolService.deleteCOOL(code);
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