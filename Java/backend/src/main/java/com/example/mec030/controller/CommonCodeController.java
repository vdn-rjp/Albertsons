package com.example.mec030.controller;

import com.example.mec030.model.CommonCode;
import com.example.mec030.service.CommonCodeService;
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
@RequestMapping("/api/commoncodes")
public class CommonCodeController {
    private final CommonCodeService commonCodeService;

    @Autowired
    public CommonCodeController(CommonCodeService commonCodeService) {
        this.commonCodeService = commonCodeService;
    }

    @GetMapping
    public List<CommonCode> getAllCommonCodes() {
        return commonCodeService.getAllCommonCodes();
    }

    @GetMapping("/{commonCode}")
    public ResponseEntity<CommonCode> getCommonCodeByCode(@PathVariable String commonCode) {
        return commonCodeService.getCommonCodeByCode(commonCode)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createCommonCode(@Valid @RequestBody CommonCode commonCode) {
        try {
            CommonCode created = commonCodeService.createCommonCode(commonCode);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (DuplicateKeyException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    @PutMapping("/{commonCode}")
    public ResponseEntity<?> updateCommonCode(@PathVariable String commonCode, @Valid @RequestBody CommonCode commonCodeObj) {
        try {
            CommonCode updated = commonCodeService.updateCommonCode(commonCode, commonCodeObj);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @DeleteMapping("/{commonCode}")
    public ResponseEntity<?> deleteCommonCode(@PathVariable String commonCode) {
        try {
            commonCodeService.deleteCommonCode(commonCode);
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