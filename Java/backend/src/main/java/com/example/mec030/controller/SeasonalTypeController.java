package com.example.mec030.controller;

import com.example.mec030.model.SeasonalType;
import com.example.mec030.service.SeasonalTypeService;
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
@RequestMapping("/api/seasonaltypes")
public class SeasonalTypeController {
    private final SeasonalTypeService seasonalTypeService;

    @Autowired
    public SeasonalTypeController(SeasonalTypeService seasonalTypeService) {
        this.seasonalTypeService = seasonalTypeService;
    }

    @GetMapping
    public List<SeasonalType> getAllSeasonalTypes() {
        return seasonalTypeService.getAllSeasonalTypes();
    }

    @GetMapping("/{code}")
    public ResponseEntity<SeasonalType> getSeasonalTypeByCode(@PathVariable String code) {
        return seasonalTypeService.getSeasonalTypeByCode(code)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createSeasonalType(@Valid @RequestBody SeasonalType code) {
        try {
            SeasonalType created = seasonalTypeService.createSeasonalType(code);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (DuplicateKeyException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    @PutMapping("/{code}")
    public ResponseEntity<?> updateSeasonalType(@PathVariable String code, @Valid @RequestBody SeasonalType codeObj) {
        try {
            SeasonalType updated = seasonalTypeService.updateSeasonalType(code, codeObj);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<?> deleteSeasonalType(@PathVariable String code) {
        try {
            seasonalTypeService.deleteSeasonalType(code);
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