package com.example.mec030.repository;

import com.example.mec030.model.COOL;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface COOLRepository extends MongoRepository<COOL, String> {
    Optional<COOL> findByCode(String code);
    boolean existsByCode(String code);
} 