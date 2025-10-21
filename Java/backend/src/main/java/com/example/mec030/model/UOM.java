package com.example.mec030.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;

/**
 * Represents a Unit of Measure (UOM).
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "uoms")
public class UOM {
    @Id
    private String id;

    @NotBlank(message = "UOM code is required.")
    private String code;

    @NotBlank(message = "Description is required.")
    private String description;
} 