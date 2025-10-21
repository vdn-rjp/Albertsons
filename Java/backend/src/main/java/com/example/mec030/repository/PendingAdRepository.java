package com.example.mec030.repository;

import com.example.mec030.model.PendingAd;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PendingAdRepository extends MongoRepository<PendingAd, String> {
    List<PendingAd> findByCic(String cic);
} 