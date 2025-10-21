package com.example.mec030.repository;

import com.example.mec030.model.ItemType;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ItemTypeRepository extends MongoRepository<ItemType, String> {
    Optional<ItemType> findByItemType(String itemType);
    boolean existsByItemType(String itemType);
} 