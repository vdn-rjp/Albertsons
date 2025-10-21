package com.example.mec030.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;

/**
 * Represents a Common Code entity for items.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "commoncodes")
public class CommonCode {
    @Id
    private String id;

    @NotBlank(message = "Common code is required.")
    private String commonCode;

    @NotBlank(message = "Description is required.")
    private String description;

    @NotBlank(message = "Pack is required.")
    private String pack;

    @NotBlank(message = "Size is required.")
    private String size;
} 