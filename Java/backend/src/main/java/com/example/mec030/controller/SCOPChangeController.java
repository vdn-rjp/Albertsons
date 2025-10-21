package com.example.mec030.controller;

import com.example.mec030.model.SCOPChange;
import com.example.mec030.service.SCOPChangeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/scopchange")
public class SCOPChangeController {
    private final SCOPChangeService scopChangeService;

    @Autowired
    public SCOPChangeController(SCOPChangeService scopChangeService) {
        this.scopChangeService = scopChangeService;
    }

    @GetMapping
    public List<SCOPChange> getAll() {
        return scopChangeService.getAll();
    }

    @GetMapping("/cic/{cic}")
    public List<SCOPChange> getByCic(@PathVariable String cic) {
        return scopChangeService.getByCic(cic);
    }

    @PostMapping
    public ResponseEntity<SCOPChange> create(@RequestBody SCOPChange scopChange) {
        return ResponseEntity.status(HttpStatus.CREATED).body(scopChangeService.create(scopChange));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        scopChangeService.delete(id);
        return ResponseEntity.noContent().build();
    }
} 