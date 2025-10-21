package com.example.mec030.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;

/**
 * Represents an Ethnic Type.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "ethnictypes")
public class EthnicType {
    @Id
    private String id;

    @NotBlank(message = "Ethnic type code is required.")
    private String code;

    @NotBlank(message = "Description is required.")
    private String description;
} 