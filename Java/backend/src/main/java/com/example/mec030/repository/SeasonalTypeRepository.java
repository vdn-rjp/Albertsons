package com.example.mec030.repository;

import com.example.mec030.model.SeasonalType;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SeasonalTypeRepository extends MongoRepository<SeasonalType, String> {
    Optional<SeasonalType> findByCode(String code);
    boolean existsByCode(String code);
} 