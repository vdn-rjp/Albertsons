package com.example.mec030.repository;

import com.example.mec030.model.PackagingType;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PackagingTypeRepository extends MongoRepository<PackagingType, String> {
    Optional<PackagingType> findByCode(String code);
    boolean existsByCode(String code);
} 