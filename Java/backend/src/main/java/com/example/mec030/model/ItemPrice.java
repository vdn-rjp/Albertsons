package com.example.mec030.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * Represents a price record for an item.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "itemprices")
public class ItemPrice {
    @Id
    private String id;

    @NotBlank(message = "Item CIC is required.")
    private String cic;

    @NotNull(message = "Price is required.")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be positive.")
    private Double price;

    @NotNull(message = "Effective date is required.")
    private Date effectiveDate;

    @NotBlank(message = "Status is required.")
    private String status;
} 