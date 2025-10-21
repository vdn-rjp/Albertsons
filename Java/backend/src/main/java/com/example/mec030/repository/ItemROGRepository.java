package com.example.mec030.repository;

import com.example.mec030.model.ItemROG;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemROGRepository extends MongoRepository<ItemROG, String> {
    List<ItemROG> findByCic(String cic);
} 