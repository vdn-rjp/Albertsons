package com.example.mec030.controller;

import com.example.mec030.model.CRC;
import com.example.mec030.service.CRCService;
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
@RequestMapping("/api/crcs")
public class CRCController {
    private final CRCService crcService;

    @Autowired
    public CRCController(CRCService crcService) {
        this.crcService = crcService;
    }

    @GetMapping
    public List<CRC> getAllCRCs() {
        return crcService.getAllCRCs();
    }

    @GetMapping("/{crc}")
    public ResponseEntity<CRC> getCRCByCode(@PathVariable String crc) {
        return crcService.getCRCByCode(crc)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createCRC(@Valid @RequestBody CRC crc) {
        try {
            CRC created = crcService.createCRC(crc);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (DuplicateKeyException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    @PutMapping("/{crc}")
    public ResponseEntity<?> updateCRC(@PathVariable String crc, @Valid @RequestBody CRC crcObj) {
        try {
            CRC updated = crcService.updateCRC(crc, crcObj);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @DeleteMapping("/{crc}")
    public ResponseEntity<?> deleteCRC(@PathVariable String crc) {
        try {
            crcService.deleteCRC(crc);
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