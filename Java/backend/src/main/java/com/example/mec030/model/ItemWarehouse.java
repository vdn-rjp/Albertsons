package com.example.mec030.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.*;

/**
 * Represents a warehouse record for an item.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "itemwarehouses")
public class ItemWarehouse {
    @Id
    private String id;

    @NotBlank(message = "Item CIC is required.")
    private String cic;

    @NotBlank(message = "Warehouse code is required.")
    private String warehouseCode;

    @NotNull(message = "Quantity is required.")
    @Min(value = 0, message = "Quantity cannot be negative.")
    private Integer quantity;

    @NotBlank(message = "Status is required.")
    private String status;
} 