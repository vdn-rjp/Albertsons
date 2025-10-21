package com.example.mec030.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;

/**
 * Represents a tax code (GST/HST, Provincial, etc.).
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "taxcodes")
public class TaxCode {
    @Id
    private String id;

    @NotBlank(message = "Tax code is required.")
    private String code;

    @NotBlank(message = "Description is required.")
    private String description;

    @NotBlank(message = "Type is required.")
    private String type;
} 