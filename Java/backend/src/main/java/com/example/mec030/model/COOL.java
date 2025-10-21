package com.example.mec030.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;

/**
 * Represents a Country of Origin Labeling (COOL) code.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "cools")
public class COOL {
    @Id
    private String id;

    @NotBlank(message = "COOL code is required.")
    private String code;

    @NotBlank(message = "Description is required.")
    private String description;
} 