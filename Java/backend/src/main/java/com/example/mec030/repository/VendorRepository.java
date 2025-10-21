package com.example.mec030.repository;

import com.example.mec030.model.Vendor;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VendorRepository extends MongoRepository<Vendor, String> {
    Optional<Vendor> findByVendorCode(String vendorCode);
    boolean existsByVendorCode(String vendorCode);
} 