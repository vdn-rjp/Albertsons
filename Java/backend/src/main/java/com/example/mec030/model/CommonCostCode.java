package com.example.mec030.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "commoncostcodes")
public class CommonCostCode {
    @Id
    private String id;

    @NotBlank(message = "Cost code is required.")
    private String costCode;

    @NotBlank(message = "Description is required.")
    private String description;
} 