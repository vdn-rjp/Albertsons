package com.example.mec030.repository;

import com.example.mec030.model.SMIC;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SMICRepository extends MongoRepository<SMIC, String> {
    Optional<SMIC> findByGroupAndCategoryAndClazzAndSclassAndSsclass(String group, String category, String clazz, String sclass, String ssclass);
} 