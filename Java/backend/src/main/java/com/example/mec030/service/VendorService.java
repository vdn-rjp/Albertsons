package com.example.mec030.service;

import com.example.mec030.model.Vendor;
import com.example.mec030.repository.VendorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.dao.DuplicateKeyException;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Service
public class VendorService {
    private final VendorRepository vendorRepository;

    @Autowired
    public VendorService(VendorRepository vendorRepository) {
        this.vendorRepository = vendorRepository;
    }

    public List<Vendor> getAllVendors() {
        return vendorRepository.findAll();
    }

    public Optional<Vendor> getVendorByCode(String vendorCode) {
        return vendorRepository.findByVendorCode(vendorCode);
    }

    public Vendor createVendor(@Valid Vendor vendor) {
        if (vendorRepository.existsByVendorCode(vendor.getVendorCode())) {
            throw new DuplicateKeyException("Vendor code already exists");
        }
        return vendorRepository.save(vendor);
    }

    public Vendor updateVendor(String vendorCode, @Valid Vendor updatedVendor) {
        Vendor existing = vendorRepository.findByVendorCode(vendorCode)
                .orElseThrow(() -> new IllegalArgumentException("Vendor not found"));
        updatedVendor.setId(existing.getId());
        return vendorRepository.save(updatedVendor);
    }

    public void deleteVendor(String vendorCode) {
        Vendor existing = vendorRepository.findByVendorCode(vendorCode)
                .orElseThrow(() -> new IllegalArgumentException("Vendor not found"));
        vendorRepository.deleteById(existing.getId());
    }
} 