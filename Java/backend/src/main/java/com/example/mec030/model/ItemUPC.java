package com.example.mec030.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.*;

/**
 * Represents a UPC cross reference record for an item.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "itemupcs")
public class ItemUPC {
    @Id
    private String id;

    @NotBlank(message = "Item CIC is required.")
    private String cic;

    @NotBlank(message = "UPC is required.")
    private String upc;

    @NotBlank(message = "Status is required.")
    private String status;

    @NotBlank(message = "Description is required.")
    private String description;

    /**
     * Type of UPC: 'PRIMARY' (default) or 'LAC' (Locally Assigned Code)
     */
    @NotBlank(message = "UPC type is required.")
    private String type; // 'PRIMARY' or 'LAC'
} 