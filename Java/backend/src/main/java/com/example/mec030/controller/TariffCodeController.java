package com.example.mec030.controller;

import com.example.mec030.model.TariffCode;
import com.example.mec030.service.TariffCodeService;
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
@RequestMapping("/api/tariffcodes")
public class TariffCodeController {
    private final TariffCodeService tariffCodeService;

    @Autowired
    public TariffCodeController(TariffCodeService tariffCodeService) {
        this.tariffCodeService = tariffCodeService;
    }

    @GetMapping
    public List<TariffCode> getAllTariffCodes() {
        return tariffCodeService.getAllTariffCodes();
    }

    @GetMapping("/{code}")
    public ResponseEntity<TariffCode> getTariffCodeByCode(@PathVariable String code) {
        return tariffCodeService.getTariffCodeByCode(code)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createTariffCode(@Valid @RequestBody TariffCode code) {
        try {
            TariffCode created = tariffCodeService.createTariffCode(code);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (DuplicateKeyException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    @PutMapping("/{code}")
    public ResponseEntity<?> updateTariffCode(@PathVariable String code, @Valid @RequestBody TariffCode codeObj) {
        try {
            TariffCode updated = tariffCodeService.updateTariffCode(code, codeObj);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<?> deleteTariffCode(@PathVariable String code) {
        try {
            tariffCodeService.deleteTariffCode(code);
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