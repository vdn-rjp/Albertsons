package com.example.mec030.repository;

import com.example.mec030.model.PendingWorkflow;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface PendingWorkflowRepository extends MongoRepository<PendingWorkflow, String> {
    Optional<PendingWorkflow> findById(String id);
    void deleteById(String id);
} 