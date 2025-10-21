package com.example.mec030.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;

/**
 * Represents a Packaging Type.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "packagingtypes")
public class PackagingType {
    @Id
    private String id;

    @NotBlank(message = "Packaging type code is required.")
    private String code;

    @NotBlank(message = "Description is required.")
    private String description;
} 