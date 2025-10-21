package com.example.mec030.repository;

import com.example.mec030.model.CommonCode;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CommonCodeRepository extends MongoRepository<CommonCode, String> {
    Optional<CommonCode> findByCommonCode(String commonCode);
    boolean existsByCommonCode(String commonCode);
} 