package com.example.mec030.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;
import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "scopchange")
public class SCOPChange {
    @Id
    private String id;
    @NotBlank
    private String cic;
    private String upc;
    private String changeType; // e.g. WEIGHT, UOM, CODE_CHANGE
    private String oldValue;
    private String newValue;
    private Date changeDate;
    // Add more fields as needed based on spec
} 