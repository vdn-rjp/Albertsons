package com.example.mec030.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;

/**
 * Represents an Item Type entity for items.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "itemtypes")
public class ItemType {
    @Id
    private String id;

    @NotBlank(message = "Item type code is required.")
    private String itemType;

    @NotBlank(message = "Description is required.")
    private String description;
} 