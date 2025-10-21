package com.example.mec030.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;

/**
 * Represents a SMIC (Standard Merchandising Information Code) entity.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "smics")
public class SMIC {
    @Id
    private String id;

    @NotBlank(message = "Group is required.")
    private String group;
    @NotBlank(message = "Category is required.")
    private String category;
    @NotBlank(message = "Class is required.")
    private String clazz;
    @NotBlank(message = "SClass is required.")
    private String sclass;
    @NotBlank(message = "SSClass is required.")
    private String ssclass;
    @NotBlank(message = "Description is required.")
    private String description;
} 