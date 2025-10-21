package com.example.mec030.repository;

import com.example.mec030.model.TaxCode;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TaxCodeRepository extends MongoRepository<TaxCode, String> {
    Optional<TaxCode> findByCode(String code);
    boolean existsByCode(String code);
} 