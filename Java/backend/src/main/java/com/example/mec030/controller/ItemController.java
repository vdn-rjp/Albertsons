package com.example.mec030.controller;

import com.example.mec030.model.Item;
import com.example.mec030.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.example.mec030.model.ItemUPC;
import com.example.mec030.service.ItemUPCService;

@RestController
@RequestMapping("/api/items")
public class ItemController {
    private final ItemService itemService;
    private final ItemUPCService itemUPCService;

    @Autowired
    public ItemController(ItemService itemService, ItemUPCService itemUPCService) {
        this.itemService = itemService;
        this.itemUPCService = itemUPCService;
    }

    /**
     * Get all items.
     */
    @GetMapping
    public List<Item> getAllItems() {
        return itemService.getAllItems();
    }

    /**
     * Get an item by CIC.
     */
    @GetMapping("/{cic}")
    public ResponseEntity<Item> getItemByCic(@PathVariable String cic) {
        return itemService.getItemByCic(cic)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Create a new item.
     */
    @PostMapping
    public ResponseEntity<?> createItem(@Valid @RequestBody Item item) {
        try {
            Item created = itemService.createItem(item);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (DuplicateKeyException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    /**
     * Update an item by CIC.
     */
    @PutMapping("/{cic}")
    public ResponseEntity<?> updateItem(@PathVariable String cic, @Valid @RequestBody Item item) {
        try {
            Item updated = itemService.updateItem(cic, item);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    /**
     * Delete an item by CIC.
     */
    @DeleteMapping("/{cic}")
    public ResponseEntity<?> deleteItem(@PathVariable String cic) {
        try {
            itemService.deleteItem(cic);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    /**
     * Merge an item.
     */
    @PostMapping("/{cic}/merge")
    public ResponseEntity<?> mergeItem(@PathVariable String cic, @RequestBody Map<String, String> body) {
        try {
            String targetCic = body.get("targetCic");
            itemService.mergeItem(cic, targetCic);
            return ResponseEntity.ok("Merge successful");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    /**
     * Change an item's code.
     */
    @PostMapping("/{cic}/change-code")
    public ResponseEntity<?> changeItemCode(@PathVariable String cic, @RequestBody Map<String, String> body) {
        System.out.println("PF6: Received oldCic=" + cic + ", body=" + body);
        try {
            String newCic = body.get("newCic");
            String smicGroup = body.get("smicGroup");
            String smicCategory = body.get("smicCategory");
            String smicClazz = body.get("smicClazz");
            String smicSclass = body.get("smicSclass");
            String smicSsclass = body.get("smicSsclass");
            itemService.changeItemCode(cic, newCic, smicGroup, smicCategory, smicClazz, smicSclass, smicSsclass);
            return ResponseEntity.ok("Code change successful");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    /**
     * Copy an item (PF24). Returns a new item object (no CIC) for use in the add form.
     */
    @PostMapping("/{cic}/copy")
    public ResponseEntity<?> copyItem(@PathVariable String cic) {
        try {
            Item copy = itemService.copyItem(cic);
            return ResponseEntity.ok(copy);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    /**
     * Cancel item creation: delete the item and all related child records for the given CIC.
     */
    @PostMapping("/{cic}/cancel")
    public ResponseEntity<?> cancelItemCreation(@PathVariable String cic) {
        try {
            itemService.cancelItemCreation(cic);
            return ResponseEntity.ok("Item and related records deleted");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    /**
     * Cancel pending merge/change (PF23) for the given CIC.
     */
    @PostMapping("/{cic}/cancel-pending")
    public ResponseEntity<?> cancelPendingWorkflow(@PathVariable String cic) {
        try {
            itemService.cancelPendingWorkflow(cic);
            return ResponseEntity.ok("Pending merge/change cancelled");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    /**
     * Get all unique Vendor Order Codes for dropdown lookup.
     */
    @GetMapping("/vendorordercodes")
    public List<String> getAllVendorOrderCodes() {
        return itemService.getAllVendorOrderCodes();
    }

    /**
     * Placeholder for PF2 Nutritional F/M (MEC280)
     */
    @PostMapping("/pf2-nutritional-info")
    public ResponseEntity<String> pf2NutritionalInfo() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("PF2 Nutritional F/M (MEC280) not implemented.");
    }
    /**
     * Placeholder for PF3 Exit / Return
     */
    @PostMapping("/pf3-exit-return")
    public ResponseEntity<String> pf3ExitReturn() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("PF3 Exit / Return not implemented.");
    }
    /**
     * Placeholder for PF4 Display Dst Cntrs/ROGs (MEC055)
     */
    @PostMapping("/pf4-display-dst-cntrs")
    public ResponseEntity<String> pf4DisplayDstCntrs() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("PF4 Display Dst Cntrs/ROGs (MEC055) not implemented.");
    }
    /**
     * Placeholder for PF5 Display Distribution Centers (MEC035)
     */
    @PostMapping("/pf5-display-dc")
    public ResponseEntity<String> pf5DisplayDistributionCenters() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("PF5 Display Distribution Centers (MEC035) not implemented.");
    }
    /**
     * Placeholder for PF8 Jurisdictional F/M (MECXXX)
     */
    @PostMapping("/pf8-jurisdictional-fm")
    public ResponseEntity<String> pf8JurisdictionalFM() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("PF8 Jurisdictional F/M (MECXXX) not implemented.");
    }
    /**
     * Placeholder for PF9 Setup Distribution Centers (MEC140)
     */
    @PostMapping("/pf9-setup-dc")
    public ResponseEntity<String> pf9SetupDistributionCenters() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("PF9 Setup Distribution Centers (MEC140) not implemented.");
    }
    /**
     * Placeholder for PF10 Dst Cntr Info (MEC040)
     */
    @PostMapping("/pf10-dst-cntr-info")
    public ResponseEntity<String> pf10DstCntrInfo() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("PF10 Dst Cntr Info (MEC040) not implemented.");
    }
    /**
     * Placeholder for PF11 Retail Info (MEC060)
     */
    @PostMapping("/pf11-retail-info")
    public ResponseEntity<String> pf11RetailInfo() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("PF11 Retail Info (MEC060) not implemented.");
    }
    /**
     * Placeholder for PF13 Independent Info (MEC050)
     */
    @PostMapping("/pf13-independent-info")
    public ResponseEntity<String> pf13IndependentInfo() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("PF13 Independent Info (MEC050) not implemented.");
    }
    /**
     * Placeholder for PF14 Environmental F/M (MEC281)
     */
    @PostMapping("/pf14-environmental-fm")
    public ResponseEntity<String> pf14EnvironmentalFM() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("PF14 Environmental F/M (MEC281) not implemented.");
    }
    /**
     * Placeholder for PF15 Main Menu
     */
    @PostMapping("/pf15-main-menu")
    public ResponseEntity<String> pf15MainMenu() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("PF15 Main Menu not implemented.");
    }
    /**
     * Placeholder for PF16 Common Codes F/M (MEC220)
     */
    @PostMapping("/pf16-common-codes-fm")
    public ResponseEntity<String> pf16CommonCodesFM() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("PF16 Common Codes F/M (MEC220) not implemented.");
    }
    /**
     * Placeholder for PF17 Multiple UPCs (MEC070)
     */
    @PostMapping("/pf17-multiple-upcs")
    public ResponseEntity<String> pf17MultipleUPCs() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("PF17 Multiple UPCs (MEC070) not implemented.");
    }
    /**
     * Placeholder for PF18 Display Group Items (MEC100)
     */
    @PostMapping("/pf18-display-group-items")
    public ResponseEntity<String> pf18DisplayGroupItems() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("PF18 Display Group Items (MEC100) not implemented.");
    }
    /**
     * Placeholder for PF19 CSC Assignment/Lookup (MEC032/034)
     */
    @PostMapping("/pf19-csc-assignment")
    public ResponseEntity<String> pf19CSCAssignment() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("PF19 CSC Assignment/Lookup (MEC032/034) not implemented.");
    }
    /**
     * Placeholder for PF20 Brand/Item Type Search (SMC020/030)
     */
    @PostMapping("/pf20-brand-item-type-search")
    public ResponseEntity<String> pf20BrandItemTypeSearch() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("PF20 Brand/Item Type Search (SMC020/030) not implemented.");
    }
    /**
     * Assign a Locally Assigned Code (LAC) UPC to a displayer item (PF21).
     * @param body { cic, upc, description }
     * @return the created ItemUPC or error
     */
    @PostMapping("/pf21-assign-display-lac")
    public ResponseEntity<?> assignDisplayLac(@RequestBody Map<String, String> body) {
        try {
            String cic = body.get("cic");
            String upc = body.get("upc");
            String description = body.get("description");
            ItemUPC lacUpc = itemUPCService.assignLacUpc(cic, upc, description);
            return ResponseEntity.ok(lacUpc);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    /**
     * Placeholder for PF22 COOP Rate Maintenance (WMC400)
     */
    @PostMapping("/pf22-coop-rate-maintenance")
    public ResponseEntity<String> pf22CoopRateMaintenance() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("PF22 COOP Rate Maintenance (WMC400) not implemented.");
    }
    /**
     * Placeholder for CLEAR (End CICS Session)
     */
    @PostMapping("/clear-session")
    public ResponseEntity<String> clearSession() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("CLEAR (End CICS Session) not implemented.");
    }
    /**
     * Placeholder for ENTER (Process input)
     */
    @PostMapping("/enter-process-input")
    public ResponseEntity<String> enterProcessInput() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("ENTER (Process input) not implemented.");
    }

    /**
     * Handle validation errors.
     */
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, String> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return errors;
    }
} 