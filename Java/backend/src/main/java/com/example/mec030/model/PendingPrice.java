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
@Document(collection = "pendingprice")
public class PendingPrice {
    @Id
    private String id;
    @NotBlank
    private String cic; // Corporate Item Code
    @NotBlank
    private String commonCode;
    private String crc;
    private Date effectiveDate;
    private Double price;
    private String status;
    // Add more fields as needed based on spec
} 