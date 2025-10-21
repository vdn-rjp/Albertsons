package com.example.mec030.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;

/**
 * Represents a Common Retail Code (CRC) entity for items.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "crcs")
public class CRC {
    @Id
    private String id;

    @NotBlank(message = "CRC is required.")
    private String crc;

    @NotBlank(message = "Description is required.")
    private String description;
} 