package com.example.mec030.controller;

import com.example.mec030.model.USItemChange;
import com.example.mec030.service.USItemChangeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/usitemchange")
public class USItemChangeController {
    private final USItemChangeService usItemChangeService;

    @Autowired
    public USItemChangeController(USItemChangeService usItemChangeService) {
        this.usItemChangeService = usItemChangeService;
    }

    @GetMapping
    public List<USItemChange> getAll() {
        return usItemChangeService.getAll();
    }

    @GetMapping("/cic/{cic}")
    public List<USItemChange> getByCic(@PathVariable String cic) {
        return usItemChangeService.getByCic(cic);
    }

    @PostMapping
    public ResponseEntity<USItemChange> create(@RequestBody USItemChange usItemChange) {
        return ResponseEntity.status(HttpStatus.CREATED).body(usItemChangeService.create(usItemChange));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        usItemChangeService.delete(id);
        return ResponseEntity.noContent().build();
    }
} 