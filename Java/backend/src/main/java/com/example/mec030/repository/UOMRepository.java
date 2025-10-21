package com.example.mec030.repository;

import com.example.mec030.model.UOM;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UOMRepository extends MongoRepository<UOM, String> {
    Optional<UOM> findByCode(String code);
    boolean existsByCode(String code);
} 