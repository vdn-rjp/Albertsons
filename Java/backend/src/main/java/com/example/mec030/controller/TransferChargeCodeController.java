package com.example.mec030.controller;

import com.example.mec030.model.TransferChargeCode;
import com.example.mec030.service.TransferChargeCodeService;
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
@RequestMapping("/api/transferchargecodes")
public class TransferChargeCodeController {
    private final TransferChargeCodeService transferChargeCodeService;

    @Autowired
    public TransferChargeCodeController(TransferChargeCodeService transferChargeCodeService) {
        this.transferChargeCodeService = transferChargeCodeService;
    }

    @GetMapping
    public List<TransferChargeCode> getAllTransferChargeCodes() {
        return transferChargeCodeService.getAllTransferChargeCodes();
    }

    @GetMapping("/{code}")
    public ResponseEntity<TransferChargeCode> getTransferChargeCodeByCode(@PathVariable String code) {
        return transferChargeCodeService.getTransferChargeCodeByCode(code)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createTransferChargeCode(@Valid @RequestBody TransferChargeCode code) {
        try {
            TransferChargeCode created = transferChargeCodeService.createTransferChargeCode(code);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (DuplicateKeyException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    @PutMapping("/{code}")
    public ResponseEntity<?> updateTransferChargeCode(@PathVariable String code, @Valid @RequestBody TransferChargeCode codeObj) {
        try {
            TransferChargeCode updated = transferChargeCodeService.updateTransferChargeCode(code, codeObj);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<?> deleteTransferChargeCode(@PathVariable String code) {
        try {
            transferChargeCodeService.deleteTransferChargeCode(code);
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