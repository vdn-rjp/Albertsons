package com.example.mec030.repository;

import com.example.mec030.model.ItemWarehouse;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemWarehouseRepository extends MongoRepository<ItemWarehouse, String> {
    List<ItemWarehouse> findByCic(String cic);
} 