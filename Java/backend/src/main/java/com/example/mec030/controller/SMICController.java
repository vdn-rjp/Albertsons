package com.example.mec030.controller;

import com.example.mec030.model.SMIC;
import com.example.mec030.service.SMICService;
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
@RequestMapping("/api/smics")
public class SMICController {
    private final SMICService smicService;

    @Autowired
    public SMICController(SMICService smicService) {
        this.smicService = smicService;
    }

    @GetMapping
    public List<SMIC> getAllSMICs() {
        return smicService.getAllSMICs();
    }

    @GetMapping("/lookup")
    public ResponseEntity<SMIC> getSMIC(@RequestParam String group, @RequestParam String category, @RequestParam String clazz, @RequestParam String sclass, @RequestParam String ssclass) {
        return smicService.getSMIC(group, category, clazz, sclass, ssclass)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createSMIC(@Valid @RequestBody SMIC smic) {
        SMIC created = smicService.createSMIC(smic);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSMIC(@PathVariable String id) {
        smicService.deleteSMIC(id);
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