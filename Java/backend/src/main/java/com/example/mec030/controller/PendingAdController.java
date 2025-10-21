package com.example.mec030.controller;

import com.example.mec030.model.PendingAd;
import com.example.mec030.service.PendingAdService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pendingad")
public class PendingAdController {
    private final PendingAdService pendingAdService;

    @Autowired
    public PendingAdController(PendingAdService pendingAdService) {
        this.pendingAdService = pendingAdService;
    }

    @GetMapping
    public List<PendingAd> getAll() {
        return pendingAdService.getAll();
    }

    @GetMapping("/cic/{cic}")
    public List<PendingAd> getByCic(@PathVariable String cic) {
        return pendingAdService.getByCic(cic);
    }

    @PostMapping
    public ResponseEntity<PendingAd> create(@RequestBody PendingAd pendingAd) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pendingAdService.create(pendingAd));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        pendingAdService.delete(id);
        return ResponseEntity.noContent().build();
    }
} 