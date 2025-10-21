package com.example.mec030.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;

/**
 * Represents a Seasonal Type.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "seasonaltypes")
public class SeasonalType {
    @Id
    private String id;

    @NotBlank(message = "Seasonal type code is required.")
    private String code;

    @NotBlank(message = "Description is required.")
    private String description;
} 