package com.example.mec030.repository;

import com.example.mec030.model.TransferChargeCode;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TransferChargeCodeRepository extends MongoRepository<TransferChargeCode, String> {
    Optional<TransferChargeCode> findByCode(String code);
    boolean existsByCode(String code);
} 