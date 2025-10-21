package com.example.mec030.repository;

import com.example.mec030.model.SCOPChange;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SCOPChangeRepository extends MongoRepository<SCOPChange, String> {
    List<SCOPChange> findByCic(String cic);
} 