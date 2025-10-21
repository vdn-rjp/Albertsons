package com.example.mec030.controller;

import com.example.mec030.model.PackagingType;
import com.example.mec030.service.PackagingTypeService;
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
@RequestMapping("/api/packagingtypes")
public class PackagingTypeController {
    private final PackagingTypeService packagingTypeService;

    @Autowired
    public PackagingTypeController(PackagingTypeService packagingTypeService) {
        this.packagingTypeService = packagingTypeService;
    }

    @GetMapping
    public List<PackagingType> getAllPackagingTypes() {
        return packagingTypeService.getAllPackagingTypes();
    }

    @GetMapping("/{code}")
    public ResponseEntity<PackagingType> getPackagingTypeByCode(@PathVariable String code) {
        return packagingTypeService.getPackagingTypeByCode(code)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createPackagingType(@Valid @RequestBody PackagingType code) {
        try {
            PackagingType created = packagingTypeService.createPackagingType(code);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (DuplicateKeyException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    @PutMapping("/{code}")
    public ResponseEntity<?> updatePackagingType(@PathVariable String code, @Valid @RequestBody PackagingType codeObj) {
        try {
            PackagingType updated = packagingTypeService.updatePackagingType(code, codeObj);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<?> deletePackagingType(@PathVariable String code) {
        try {
            packagingTypeService.deletePackagingType(code);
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