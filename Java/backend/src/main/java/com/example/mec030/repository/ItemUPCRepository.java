package com.example.mec030.repository;

import com.example.mec030.model.ItemUPC;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemUPCRepository extends MongoRepository<ItemUPC, String> {
    List<ItemUPC> findByCic(String cic);
    List<ItemUPC> findByUpc(String upc);
} 