package com.example.mec030.repository;

import com.example.mec030.model.Brand;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BrandRepository extends MongoRepository<Brand, String> {
    Optional<Brand> findByBrandCode(String brandCode);
    boolean existsByBrandCode(String brandCode);
} 