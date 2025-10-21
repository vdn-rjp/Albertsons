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
@Document(collection = "usitemchange")
public class USItemChange {
    @Id
    private String id;
    @NotBlank
    private String cic;
    private String upc;
    private String smicGroup;
    private String smicCategory;
    private String smicClazz;
    private String smicSclass;
    private String smicSsclass;
    private String description;
    private String status;
    private Date changeDate;
    private String changeType; // e.g. SMIC, DESC, STATUS
    // Add more fields as needed based on spec
} 