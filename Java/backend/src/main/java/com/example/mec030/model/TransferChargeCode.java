package com.example.mec030.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;

/**
 * Represents a Transfer Charge Code.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "transferchargecodes")
public class TransferChargeCode {
    @Id
    private String id;

    @NotBlank(message = "Transfer charge code is required.")
    private String code;

    @NotBlank(message = "Description is required.")
    private String description;
} 