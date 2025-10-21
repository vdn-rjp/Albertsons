package com.example.mec030.repository;

import com.example.mec030.model.Item;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ItemRepository extends MongoRepository<Item, String> {
    Optional<Item> findByCic(String cic);
    boolean existsByCic(String cic);
    boolean existsByUpc(String upc);
    List<Item> findAllByUpc(String upc);
} 