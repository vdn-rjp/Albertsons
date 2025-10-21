package com.example.mec030.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * Represents an audit trail record for an item field change.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "itemaudits")
public class ItemAudit {
    @Id
    private String id;

    @NotBlank(message = "Item CIC is required.")
    private String cic;

    @NotBlank(message = "Field name is required.")
    private String fieldName;

    @NotBlank(message = "Old value is required.")
    private String oldValue;

    @NotBlank(message = "New value is required.")
    private String newValue;

    @NotBlank(message = "User ID is required.")
    private String userId;

    @NotNull(message = "Timestamp is required.")
    private Date timestamp;
} 