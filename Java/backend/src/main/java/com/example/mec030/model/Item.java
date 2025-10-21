package com.example.mec030.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * Represents a corporate item in the merchandising system.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "items")
public class Item {
    @Id
    private String id;

    @NotBlank(message = "Corporate Item Code (CIC) is required.")
    @Size(min = 8, max = 8, message = "CIC must be 8 characters.")
    private String cic;

    @NotBlank(message = "UPC is required.")
    private String upc;

    @NotBlank(message = "SMIC Group is required.")
    private String smicGroup;

    @NotBlank(message = "SMIC Category is required.")
    private String smicCategory;

    @NotBlank(message = "SMIC Class is required.")
    private String smicClazz;

    @NotBlank(message = "SMIC SClass is required.")
    private String smicSclass;

    @NotBlank(message = "SMIC SSClass is required.")
    private String smicSsclass;

    @NotBlank(message = "Merchandising Description is required.")
    @Size(max = 40)
    private String merchDesc;

    @Size(max = 30)
    private String whseDesc;

    @Size(max = 64)
    private String signScaleDesc;

    @Size(max = 75)
    private String internetDesc;

    @NotBlank(message = "Status is required.")
    @Pattern(regexp = "[VDSN]", message = "Status must be one of V, D, S, N.")
    private String corpStatus;

    private Date statusDate;
    private Date newDate;

    @NotBlank(message = "Buyer number is required.")
    @Size(min = 2, max = 2)
    private String buyer;

    @NotBlank(message = "Item Type is required.")
    private String itemType;

    @NotBlank(message = "Brand Code is required.")
    private String brandCode;

    // Example flag fields
    private boolean displayItem;
    private boolean otb;
    private boolean organic;
    private boolean healthmark;
    private boolean internetItem;

    @NotBlank(message = "Vendor Code is required.")
    private String vendorCode;

    @NotBlank(message = "Common Code is required.")
    private String commonCode;

    // Common Cost Code (required if Common Code is set)
    private String commonCostCode;

    @NotBlank(message = "Common Retail Code (CRC) is required.")
    private String crc;

    // Merchandising attributes
    private String packDescSize; // e.g. "12x500ml"
    private String numSize;      // e.g. "12"
    private String uom;         // e.g. "EA"
    private String tax;         // e.g. "TX01"
    private String cool;        // e.g. "US"
    private String packaging;   // e.g. "BOX"
    private String ethnic;      // e.g. "ETH01"
    private String seasonal;    // e.g. "SEAS01"
    private String transferCharge; // e.g. "TC01"
    private String tariff;         // e.g. "TAR01"

    // Vendor Order Code (VOC)
    private String vendorOrderCode;

    // Add more fields as needed based on the spec
} 