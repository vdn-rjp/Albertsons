package com.example.mec030.controller;

import com.example.mec030.model.CommonCostCode;
import com.example.mec030.repository.CommonCostCodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/commoncostcodes")
public class CommonCostCodeController {
    @Autowired
    private CommonCostCodeRepository repository;

    @GetMapping
    public List<CommonCostCode> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{costCode}")
    public ResponseEntity<CommonCostCode> getByCostCode(@PathVariable String costCode) {
        Optional<CommonCostCode> code = repository.findByCostCode(costCode);
        return code.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public CommonCostCode create(@RequestBody CommonCostCode code) {
        return repository.save(code);
    }

    @PutMapping("/{costCode}")
    public ResponseEntity<CommonCostCode> update(@PathVariable String costCode, @RequestBody CommonCostCode code) {
        Optional<CommonCostCode> existing = repository.findByCostCode(costCode);
        if (existing.isPresent()) {
            CommonCostCode toUpdate = existing.get();
            toUpdate.setDescription(code.getDescription());
            return ResponseEntity.ok(repository.save(toUpdate));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{costCode}")
    public ResponseEntity<Void> delete(@PathVariable String costCode) {
        Optional<CommonCostCode> existing = repository.findByCostCode(costCode);
        if (existing.isPresent()) {
            repository.delete(existing.get());
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
} 