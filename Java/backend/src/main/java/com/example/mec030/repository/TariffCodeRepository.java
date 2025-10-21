package com.example.mec030.repository;

import com.example.mec030.model.TariffCode;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TariffCodeRepository extends MongoRepository<TariffCode, String> {
    Optional<TariffCode> findByCode(String code);
    boolean existsByCode(String code);
} 