package com.example.mec030.model;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder
@Document(collection = "cic_counters")
public class CICCounter {
    @Id
    private String id; // e.g., SMIC group/category key
    private long nextCic;
} 