package com.example.mec030.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.*;

/**
 * Represents a Retail Ordering Group (ROG) record for an item.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "itemrogs")
public class ItemROG {
    @Id
    private String id;

    @NotBlank(message = "Item CIC is required.")
    private String cic;

    @NotBlank(message = "ROG code is required.")
    private String rogCode;

    @NotBlank(message = "Status is required.")
    private String status;

    @NotBlank(message = "Description is required.")
    private String description;
} 