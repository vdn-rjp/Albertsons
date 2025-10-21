package com.example.mec030.controller;

import com.example.mec030.model.TaxCode;
import com.example.mec030.service.TaxCodeService;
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
@RequestMapping("/api/taxcodes")
public class TaxCodeController {
    private final TaxCodeService taxCodeService;

    @Autowired
    public TaxCodeController(TaxCodeService taxCodeService) {
        this.taxCodeService = taxCodeService;
    }

    @GetMapping
    public List<TaxCode> getAllTaxCodes() {
        return taxCodeService.getAllTaxCodes();
    }

    @GetMapping("/{code}")
    public ResponseEntity<TaxCode> getTaxCodeByCode(@PathVariable String code) {
        return taxCodeService.getTaxCodeByCode(code)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createTaxCode(@Valid @RequestBody TaxCode taxCode) {
        try {
            TaxCode created = taxCodeService.createTaxCode(taxCode);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (DuplicateKeyException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    @PutMapping("/{code}")
    public ResponseEntity<?> updateTaxCode(@PathVariable String code, @Valid @RequestBody TaxCode taxCode) {
        try {
            TaxCode updated = taxCodeService.updateTaxCode(code, taxCode);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<?> deleteTaxCode(@PathVariable String code) {
        try {
            taxCodeService.deleteTaxCode(code);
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