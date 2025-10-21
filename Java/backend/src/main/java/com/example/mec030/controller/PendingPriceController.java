package com.example.mec030.controller;

import com.example.mec030.model.PendingPrice;
import com.example.mec030.service.PendingPriceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pendingprice")
public class PendingPriceController {
    private final PendingPriceService pendingPriceService;

    @Autowired
    public PendingPriceController(PendingPriceService pendingPriceService) {
        this.pendingPriceService = pendingPriceService;
    }

    @GetMapping
    public List<PendingPrice> getAll() {
        return pendingPriceService.getAll();
    }

    @GetMapping("/cic/{cic}")
    public List<PendingPrice> getByCic(@PathVariable String cic) {
        return pendingPriceService.getByCic(cic);
    }

    @PostMapping
    public ResponseEntity<PendingPrice> create(@RequestBody PendingPrice pendingPrice) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pendingPriceService.create(pendingPrice));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        pendingPriceService.delete(id);
        return ResponseEntity.noContent().build();
    }
} 