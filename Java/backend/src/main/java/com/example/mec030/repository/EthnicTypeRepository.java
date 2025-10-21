package com.example.mec030.repository;

import com.example.mec030.model.EthnicType;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EthnicTypeRepository extends MongoRepository<EthnicType, String> {
    Optional<EthnicType> findByCode(String code);
    boolean existsByCode(String code);
} 