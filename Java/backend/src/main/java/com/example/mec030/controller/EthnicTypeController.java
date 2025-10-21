package com.example.mec030.controller;

import com.example.mec030.model.EthnicType;
import com.example.mec030.service.EthnicTypeService;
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
@RequestMapping("/api/ethnictypes")
public class EthnicTypeController {
    private final EthnicTypeService ethnicTypeService;

    @Autowired
    public EthnicTypeController(EthnicTypeService ethnicTypeService) {
        this.ethnicTypeService = ethnicTypeService;
    }

    @GetMapping
    public List<EthnicType> getAllEthnicTypes() {
        return ethnicTypeService.getAllEthnicTypes();
    }

    @GetMapping("/{code}")
    public ResponseEntity<EthnicType> getEthnicTypeByCode(@PathVariable String code) {
        return ethnicTypeService.getEthnicTypeByCode(code)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createEthnicType(@Valid @RequestBody EthnicType code) {
        try {
            EthnicType created = ethnicTypeService.createEthnicType(code);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (DuplicateKeyException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    @PutMapping("/{code}")
    public ResponseEntity<?> updateEthnicType(@PathVariable String code, @Valid @RequestBody EthnicType codeObj) {
        try {
            EthnicType updated = ethnicTypeService.updateEthnicType(code, codeObj);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<?> deleteEthnicType(@PathVariable String code) {
        try {
            ethnicTypeService.deleteEthnicType(code);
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