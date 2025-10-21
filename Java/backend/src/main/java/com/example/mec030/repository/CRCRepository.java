package com.example.mec030.repository;

import com.example.mec030.model.CRC;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CRCRepository extends MongoRepository<CRC, String> {
    Optional<CRC> findByCrc(String crc);
    boolean existsByCrc(String crc);
} 