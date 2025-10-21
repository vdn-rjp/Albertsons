package com.example.mec030.repository;

import com.example.mec030.model.ItemPrice;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemPriceRepository extends MongoRepository<ItemPrice, String> {
    List<ItemPrice> findByCic(String cic);
} 