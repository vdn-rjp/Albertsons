package com.example.mec030.repository;

import com.example.mec030.model.CommonCostCode;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CommonCostCodeRepository extends MongoRepository<CommonCostCode, String> {
    Optional<CommonCostCode> findByCostCode(String costCode);
    boolean existsByCostCode(String costCode);
} 