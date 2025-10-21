package com.example.mec030.repository;

import com.example.mec030.model.CICCounter;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CICCounterRepository extends MongoRepository<CICCounter, String> {
} 