package com.example.mec030.repository;

import com.example.mec030.model.PendingPrice;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PendingPriceRepository extends MongoRepository<PendingPrice, String> {
    List<PendingPrice> findByCic(String cic);
} 