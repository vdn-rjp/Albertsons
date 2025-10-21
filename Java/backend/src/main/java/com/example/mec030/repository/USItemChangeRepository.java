package com.example.mec030.repository;

import com.example.mec030.model.USItemChange;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface USItemChangeRepository extends MongoRepository<USItemChange, String> {
    List<USItemChange> findByCic(String cic);
} 