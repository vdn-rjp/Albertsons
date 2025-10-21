package com.example.mec030.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;

/**
 * Represents a Brand entity for items.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "brands")
public class Brand {
    @Id
    private String id;

    @NotBlank(message = "Brand code is required.")
    private String brandCode;

    @NotBlank(message = "Brand name is required.")
    private String brandName;
} 