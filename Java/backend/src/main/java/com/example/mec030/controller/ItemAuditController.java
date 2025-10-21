package com.example.mec030.controller;

import com.example.mec030.model.ItemAudit;
import com.example.mec030.service.ItemAuditService;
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
@RequestMapping("/api/itemaudits")
public class ItemAuditController {
    private final ItemAuditService itemAuditService;

    @Autowired
    public ItemAuditController(ItemAuditService itemAuditService) {
        this.itemAuditService = itemAuditService;
    }

    @GetMapping
    public List<ItemAudit> getAllAudits() {
        return itemAuditService.getAllAudits();
    }

    @GetMapping("/item/{cic}")
    public List<ItemAudit> getAuditsByCic(@PathVariable String cic) {
        return itemAuditService.getAuditsByCic(cic);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemAudit> getAuditById(@PathVariable String id) {
        return itemAuditService.getAuditById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createAudit(@Valid @RequestBody ItemAudit audit) {
        try {
            ItemAudit created = itemAuditService.createAudit(audit);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAudit(@PathVariable String id) {
        itemAuditService.deleteAudit(id);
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