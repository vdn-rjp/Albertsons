package com.example.mec030.repository;

import com.example.mec030.model.ItemAudit;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemAuditRepository extends MongoRepository<ItemAudit, String> {
    List<ItemAudit> findByCic(String cic);
} 