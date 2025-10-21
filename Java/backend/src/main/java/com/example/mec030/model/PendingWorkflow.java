package com.example.mec030.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "pending_workflows")
public class PendingWorkflow {
    @Id
    private String id; // CIC
    private String type; // MERGE or CHANGE
    private String targetCic;
    private Date timestamp;
} 