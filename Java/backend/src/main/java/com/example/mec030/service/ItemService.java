package com.example.mec030.service;

import com.example.mec030.model.Item;
import com.example.mec030.repository.ItemRepository;
import com.example.mec030.repository.BrandRepository;
import com.example.mec030.repository.ItemTypeRepository;
import com.example.mec030.repository.VendorRepository;
import com.example.mec030.repository.SMICRepository;
import com.example.mec030.repository.CommonCodeRepository;
import com.example.mec030.repository.CRCRepository;
import com.example.mec030.service.ItemAuditService;
import com.example.mec030.service.ItemPriceService;
import com.example.mec030.service.ItemWarehouseService;
import com.example.mec030.service.ItemROGService;
import com.example.mec030.service.ItemUPCService;
import com.example.mec030.model.ItemAudit;
import com.example.mec030.repository.CICCounterRepository;
import com.example.mec030.model.CICCounter;
import com.example.mec030.model.PendingWorkflow;
import com.example.mec030.repository.PendingWorkflowRepository;
import com.example.mec030.service.PendingAdService;
import com.example.mec030.service.PendingPriceService;
import com.example.mec030.service.USItemChangeService;
import com.example.mec030.service.SCOPChangeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.dao.DuplicateKeyException;

import jakarta.validation.Valid;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Validated
public class ItemService {
    private final ItemRepository itemRepository;
    private final BrandRepository brandRepository;
    private final ItemTypeRepository itemTypeRepository;
    private final VendorRepository vendorRepository;
    private final SMICRepository smicRepository;
    private final CommonCodeRepository commonCodeRepository;
    private final CRCRepository crcRepository;
    private final ItemAuditService itemAuditService;
    private final ItemPriceService itemPriceService;
    private final ItemWarehouseService itemWarehouseService;
    private final ItemROGService itemROGService;
    private final ItemUPCService itemUPCService;
    private final CICCounterRepository cicCounterRepository;
    private final MongoOperations mongoOperations;
    private final PendingWorkflowRepository pendingWorkflowRepository;
    private final PendingAdService pendingAdService;
    private final PendingPriceService pendingPriceService;
    private final USItemChangeService usItemChangeService;
    private final SCOPChangeService scopChangeService;
    private static final Map<String, Set<String>> groupToTypes = Map.of(
        "A1", Set.of("001", "002"),
        "B2", Set.of("002")
    );

    @Autowired
    public ItemService(ItemRepository itemRepository,
                      BrandRepository brandRepository,
                      ItemTypeRepository itemTypeRepository,
                      VendorRepository vendorRepository,
                      SMICRepository smicRepository,
                      CommonCodeRepository commonCodeRepository,
                      CRCRepository crcRepository,
                      ItemAuditService itemAuditService,
                      ItemPriceService itemPriceService,
                      ItemWarehouseService itemWarehouseService,
                      ItemROGService itemROGService,
                      ItemUPCService itemUPCService,
                      CICCounterRepository cicCounterRepository,
                      MongoOperations mongoOperations,
                      PendingWorkflowRepository pendingWorkflowRepository,
                      PendingAdService pendingAdService,
                      PendingPriceService pendingPriceService,
                      USItemChangeService usItemChangeService,
                      SCOPChangeService scopChangeService) {
        this.itemRepository = itemRepository;
        this.brandRepository = brandRepository;
        this.itemTypeRepository = itemTypeRepository;
        this.vendorRepository = vendorRepository;
        this.smicRepository = smicRepository;
        this.commonCodeRepository = commonCodeRepository;
        this.crcRepository = crcRepository;
        this.itemAuditService = itemAuditService;
        this.itemPriceService = itemPriceService;
        this.itemWarehouseService = itemWarehouseService;
        this.itemROGService = itemROGService;
        this.itemUPCService = itemUPCService;
        this.cicCounterRepository = cicCounterRepository;
        this.mongoOperations = mongoOperations;
        this.pendingWorkflowRepository = pendingWorkflowRepository;
        this.pendingAdService = pendingAdService;
        this.pendingPriceService = pendingPriceService;
        this.usItemChangeService = usItemChangeService;
        this.scopChangeService = scopChangeService;
    }

    /**
     * Get all items.
     */
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    /**
     * Get an item by CIC.
     */
    public Optional<Item> getItemByCic(String cic) {
        return itemRepository.findByCic(cic);
    }

    /**
     * Create a new item with validation and duplicate checks.
     */
    public Item createItem(@Valid Item item) {
        // PST defaulting for Canadian items
        if ("CA".equalsIgnoreCase(item.getCool()) && (item.getTax() == null || item.getTax().isEmpty())) {
            item.setTax("B");
        }
        // Assign CIC automatically based on SMIC group/category
        String cicKey = item.getSmicGroup() + "-" + item.getSmicCategory();
        Query query = new Query(Criteria.where("_id").is(cicKey));
        Update update = new Update().inc("nextCic", 1);
        FindAndModifyOptions options = FindAndModifyOptions.options().upsert(true).returnNew(true);
        CICCounter counter = mongoOperations.findAndModify(query, update, options, CICCounter.class);
        String newCic = String.format("%s%s%06d", item.getSmicGroup(), item.getSmicCategory(), counter.getNextCic());
        item.setCic(newCic);
        if (itemRepository.existsByCic(item.getCic())) {
            throw new DuplicateKeyException("CIC already exists");
        }
        if (itemRepository.existsByUpc(item.getUpc())) {
            throw new DuplicateKeyException("UPC already exists");
        }
        // Cross-entity validation
        if (!brandRepository.existsByBrandCode(item.getBrandCode())) {
            throw new IllegalArgumentException("Brand code does not exist");
        }
        if (!itemTypeRepository.existsByItemType(item.getItemType())) {
            throw new IllegalArgumentException("Item type does not exist");
        }
        if (!vendorRepository.existsByVendorCode(item.getVendorCode())) {
            throw new IllegalArgumentException("Vendor code does not exist");
        }
        if (!smicRepository.findByGroupAndCategoryAndClazzAndSclassAndSsclass(
                item.getSmicGroup(), item.getSmicCategory(), item.getSmicClazz(), item.getSmicSclass(), item.getSmicSsclass()).isPresent()) {
            throw new IllegalArgumentException("SMIC (group/category/class/sclass/ssclass) does not exist");
        }
        if (!commonCodeRepository.existsByCommonCode(item.getCommonCode())) {
            throw new IllegalArgumentException("Common code does not exist");
        }
        if (!crcRepository.existsByCrc(item.getCrc())) {
            throw new IllegalArgumentException("CRC does not exist");
        }
        // Common Cost Code validation
        boolean commonCodeSet = item.getCommonCode() != null && !item.getCommonCode().isEmpty() && !"0".equals(item.getCommonCode());
        boolean commonCostCodeSet = item.getCommonCostCode() != null && !item.getCommonCostCode().isEmpty() && !"0".equals(item.getCommonCostCode());
        if (commonCodeSet && !commonCostCodeSet) {
            throw new IllegalArgumentException("Common Cost Code is required if Common Code is entered");
        }
        if (!commonCodeSet && commonCostCodeSet) {
            throw new IllegalArgumentException("Common Cost Code must be empty/zero if Common Code is empty/zero");
        }
        // Vendor Order Code (VOC) validation
        // (Check digit validation removed)
        if (item.isInternetItem()) {
            if (item.getVendorOrderCode() == null || item.getVendorOrderCode().isEmpty() || "0".equals(item.getVendorOrderCode())) {
                throw new IllegalArgumentException("Vendor Order Code is required for internet items");
            }
            // Uniqueness check
            if (itemRepository.findAll().stream().anyMatch(i -> i.getVendorOrderCode() != null && i.getVendorOrderCode().equals(item.getVendorOrderCode()))) {
                throw new IllegalArgumentException("Vendor Order Code must be unique for internet items");
            }
        }
        // Cross-entity validation: itemType valid for smicGroup
        if (groupToTypes.containsKey(item.getSmicGroup()) && !groupToTypes.get(item.getSmicGroup()).contains(item.getItemType())) {
            throw new IllegalArgumentException("Item type " + item.getItemType() + " is not valid for SMIC group " + item.getSmicGroup());
        }
        return itemRepository.save(item);
    }

    /**
     * Update an existing item by CIC.
     */
    public Item updateItem(String cic, @Valid Item updatedItem) {
        System.out.println("UPDATE: Received update for cic='" + cic + "', incoming id='" + updatedItem.getId() + "'");
        Item existing = itemRepository.findByCic(cic)
                .orElseThrow(() -> {
                    System.out.println("UPDATE: Item with CIC '" + cic + "' NOT FOUND in DB!");
                    return new IllegalArgumentException("Item not found");
                });
        System.out.println("UPDATE: Found item in DB: " + existing);
        // Cross-entity validation (same as create)
        if (!brandRepository.existsByBrandCode(updatedItem.getBrandCode())) {
            throw new IllegalArgumentException("Brand code does not exist");
        }
        if (!itemTypeRepository.existsByItemType(updatedItem.getItemType())) {
            throw new IllegalArgumentException("Item type does not exist");
        }
        if (!vendorRepository.existsByVendorCode(updatedItem.getVendorCode())) {
            throw new IllegalArgumentException("Vendor code does not exist");
        }
        if (!smicRepository.findByGroupAndCategoryAndClazzAndSclassAndSsclass(
                updatedItem.getSmicGroup(), updatedItem.getSmicCategory(), updatedItem.getSmicClazz(), updatedItem.getSmicSclass(), updatedItem.getSmicSsclass()).isPresent()) {
            throw new IllegalArgumentException("SMIC (group/category/class/sclass/ssclass) does not exist");
        }
        if (!commonCodeRepository.existsByCommonCode(updatedItem.getCommonCode())) {
            throw new IllegalArgumentException("Common code does not exist");
        }
        if (!crcRepository.existsByCrc(updatedItem.getCrc())) {
            throw new IllegalArgumentException("CRC does not exist");
        }
        // Common Cost Code validation
        boolean updatedCommonCodeSet = updatedItem.getCommonCode() != null && !updatedItem.getCommonCode().isEmpty() && !"0".equals(updatedItem.getCommonCode());
        boolean updatedCommonCostCodeSet = updatedItem.getCommonCostCode() != null && !updatedItem.getCommonCostCode().isEmpty() && !"0".equals(updatedItem.getCommonCostCode());
        if (updatedCommonCodeSet && !updatedCommonCostCodeSet) {
            throw new IllegalArgumentException("Common Cost Code is required if Common Code is entered");
        }
        if (!updatedCommonCodeSet && updatedCommonCostCodeSet) {
            throw new IllegalArgumentException("Common Cost Code must be empty/zero if Common Code is empty/zero");
        }
        // Vendor Order Code (VOC) validation
        // (Check digit validation removed)
        if (updatedItem.isInternetItem()) {
            if (updatedItem.getVendorOrderCode() == null || updatedItem.getVendorOrderCode().isEmpty() || "0".equals(updatedItem.getVendorOrderCode())) {
                throw new IllegalArgumentException("Vendor Order Code is required for internet items");
            }
            // Uniqueness check (exclude self)
            if (itemRepository.findAll().stream().anyMatch(i -> !i.getCic().equals(cic) && i.getVendorOrderCode() != null && i.getVendorOrderCode().equals(updatedItem.getVendorOrderCode()))) {
                throw new IllegalArgumentException("Vendor Order Code must be unique for internet items");
            }
        }
        // Cross-entity validation: itemType valid for smicGroup
        if (groupToTypes.containsKey(updatedItem.getSmicGroup()) && !groupToTypes.get(updatedItem.getSmicGroup()).contains(updatedItem.getItemType())) {
            throw new IllegalArgumentException("Item type " + updatedItem.getItemType() + " is not valid for SMIC group " + updatedItem.getSmicGroup());
        }
        // Ripple update and audit trail logic
        boolean statusChanged = !existing.getCorpStatus().equals(updatedItem.getCorpStatus());
        boolean smicChanged = !existing.getSmicGroup().equals(updatedItem.getSmicGroup()) ||
                             !existing.getSmicCategory().equals(updatedItem.getSmicCategory()) ||
                             !existing.getSmicClazz().equals(updatedItem.getSmicClazz()) ||
                             !existing.getSmicSclass().equals(updatedItem.getSmicSclass()) ||
                             !existing.getSmicSsclass().equals(updatedItem.getSmicSsclass());
        boolean descChanged = !existing.getMerchDesc().equals(updatedItem.getMerchDesc());
        boolean commonCodeChanged = !existing.getCommonCode().equals(updatedItem.getCommonCode());
        boolean crcChanged = !existing.getCrc().equals(updatedItem.getCrc());
        // Determine country (US/CA) from 'cool' field
        String country = updatedItem.getCool();
        // Ripple to PendingAd and PendingPrice if commonCode or CRC changed
        if (commonCodeChanged || crcChanged) {
            pendingAdService.create(
                com.example.mec030.model.PendingAd.builder()
                    .cic(cic)
                    .commonCode(updatedItem.getCommonCode())
                    .crc(updatedItem.getCrc())
                    .effectiveDate(new java.util.Date())
                    .status(updatedItem.getCorpStatus())
                    .build()
            );
            pendingPriceService.create(
                com.example.mec030.model.PendingPrice.builder()
                    .cic(cic)
                    .commonCode(updatedItem.getCommonCode())
                    .crc(updatedItem.getCrc())
                    .effectiveDate(new java.util.Date())
                    .price(null) // Set if you have price info
                    .status(updatedItem.getCorpStatus())
                    .build()
            );
        }
        // Ripple to USItemChange or SCOPChange if SMIC, description, or status changed
        if (smicChanged || descChanged || statusChanged) {
            if ("US".equalsIgnoreCase(country)) {
                usItemChangeService.create(
                    com.example.mec030.model.USItemChange.builder()
                        .cic(cic)
                        .upc(updatedItem.getUpc())
                        .smicGroup(updatedItem.getSmicGroup())
                        .smicCategory(updatedItem.getSmicCategory())
                        .smicClazz(updatedItem.getSmicClazz())
                        .smicSclass(updatedItem.getSmicSclass())
                        .smicSsclass(updatedItem.getSmicSsclass())
                        .description(updatedItem.getMerchDesc())
                        .status(updatedItem.getCorpStatus())
                        .changeDate(new java.util.Date())
                        .changeType(smicChanged ? "SMIC" : descChanged ? "DESC" : "STATUS")
                        .build()
                );
            } else if ("CA".equalsIgnoreCase(country)) {
                scopChangeService.create(
                    com.example.mec030.model.SCOPChange.builder()
                        .cic(cic)
                        .upc(updatedItem.getUpc())
                        .changeType(smicChanged ? "SMIC" : descChanged ? "DESC" : "STATUS")
                        .oldValue(smicChanged ? existing.getSmicGroup() : descChanged ? existing.getMerchDesc() : existing.getCorpStatus())
                        .newValue(smicChanged ? updatedItem.getSmicGroup() : descChanged ? updatedItem.getMerchDesc() : updatedItem.getCorpStatus())
                        .changeDate(new java.util.Date())
                        .build()
                );
            }
        }
        if (!existing.getCorpStatus().equals(updatedItem.getCorpStatus())) {
            // Prevent status change to 'D' if any warehouse is not 'D'
            if ("D".equals(updatedItem.getCorpStatus())) {
                boolean anyNotD = itemWarehouseService.getWarehousesByCic(cic).stream()
                    .anyMatch(wh -> !"D".equals(wh.getStatus()));
                if (anyNotD) {
                    throw new IllegalArgumentException("Cannot discontinue item: not all warehouses are discontinued");
                }
            }
            // Ripple: update status in child tables
            itemPriceService.getPricesByCic(cic).forEach(price -> {
                price.setStatus(updatedItem.getCorpStatus());
                itemPriceService.updatePrice(price.getId(), price);
            });
            itemWarehouseService.getWarehousesByCic(cic).forEach(wh -> {
                wh.setStatus(updatedItem.getCorpStatus());
                itemWarehouseService.updateWarehouse(wh.getId(), wh);
            });
            itemROGService.getROGsByCic(cic).forEach(rog -> {
                rog.setStatus(updatedItem.getCorpStatus());
                itemROGService.updateROG(rog.getId(), rog);
            });
            itemUPCService.getUPCsByCic(cic).forEach(upc -> {
                upc.setStatus(updatedItem.getCorpStatus());
                itemUPCService.updateUPC(upc.getId(), upc);
            });
            // Audit
            itemAuditService.createAudit(ItemAudit.builder()
                    .cic(cic)
                    .fieldName("corpStatus")
                    .oldValue(existing.getCorpStatus())
                    .newValue(updatedItem.getCorpStatus())
                    .userId("system")
                    .timestamp(new Date())
                    .build());
        }
        if (!existing.getSmicGroup().equals(updatedItem.getSmicGroup())) {
            itemAuditService.createAudit(ItemAudit.builder()
                    .cic(cic)
                    .fieldName("smicGroup")
                    .oldValue(existing.getSmicGroup())
                    .newValue(updatedItem.getSmicGroup())
                    .userId("system")
                    .timestamp(new Date())
                    .build());
        }
        if (!existing.getCommonCode().equals(updatedItem.getCommonCode())) {
            // Only update commonCode in Item and audit
            itemAuditService.createAudit(ItemAudit.builder()
                    .cic(cic)
                    .fieldName("commonCode")
                    .oldValue(existing.getCommonCode())
                    .newValue(updatedItem.getCommonCode())
                    .userId("system")
                    .timestamp(new Date())
                    .build());
        }
        updatedItem.setId(existing.getId());
        return itemRepository.save(updatedItem);
    }

    /**
     * Delete an item by CIC.
     */
    public void deleteItem(String cic) {
        Item existing = itemRepository.findByCic(cic)
                .orElseThrow(() -> new IllegalArgumentException("Item not found"));
        itemRepository.deleteById(existing.getId());
    }

    /**
     * Merge another item into this one.
     */
    public void mergeItem(String sourceCic, String targetCic) {
        if (sourceCic.equals(targetCic)) {
            throw new IllegalArgumentException("Source and target CIC cannot be the same");
        }
        Item source = itemRepository.findByCic(sourceCic)
                .orElseThrow(() -> new IllegalArgumentException("Source item not found"));
        Item target = itemRepository.findByCic(targetCic)
                .orElseThrow(() -> new IllegalArgumentException("Target item not found"));
        // Validation: target must not be discontinued
        if ("D".equals(target.getCorpStatus())) {
            throw new IllegalArgumentException("Cannot merge into a discontinued item");
        }
        // Validation: key attributes must match (example: vendorCode, itemType, brandCode)
        if (!source.getVendorCode().equals(target.getVendorCode()) ||
            !source.getItemType().equals(target.getItemType()) ||
            !source.getBrandCode().equals(target.getBrandCode())) {
            throw new IllegalArgumentException("Key attributes do not match for merge");
        }
        // Prevent duplicate warehouses or UPCs
        var targetWarehouses = itemWarehouseService.getWarehousesByCic(targetCic);
        var sourceWarehouses = itemWarehouseService.getWarehousesByCic(sourceCic);
        for (var sw : sourceWarehouses) {
            if (targetWarehouses.stream().anyMatch(tw -> tw.getWarehouseCode().equals(sw.getWarehouseCode()))) {
                throw new IllegalArgumentException("Duplicate warehouse code on merge");
            }
        }
        var targetUPCs = itemUPCService.getUPCsByCic(targetCic);
        var sourceUPCs = itemUPCService.getUPCsByCic(sourceCic);
        for (var su : sourceUPCs) {
            if (targetUPCs.stream().anyMatch(tu -> tu.getUpc().equals(su.getUpc()))) {
                throw new IllegalArgumentException("Duplicate UPC on merge");
            }
        }
        // Move all child records from source to target
        itemPriceService.getPricesByCic(sourceCic).forEach(price -> {
            price.setCic(targetCic);
            itemPriceService.updatePrice(price.getId(), price);
        });
        sourceWarehouses.forEach(wh -> {
            wh.setCic(targetCic);
            itemWarehouseService.updateWarehouse(wh.getId(), wh);
        });
        itemROGService.getROGsByCic(sourceCic).forEach(rog -> {
            rog.setCic(targetCic);
            itemROGService.updateROG(rog.getId(), rog);
        });
        sourceUPCs.forEach(upc -> {
            upc.setCic(targetCic);
            itemUPCService.updateUPC(upc.getId(), upc);
        });
        // Delete the source item
        itemRepository.deleteById(source.getId());
        // Audit
        itemAuditService.createAudit(ItemAudit.builder()
                .cic(targetCic)
                .fieldName("merge")
                .oldValue(sourceCic)
                .newValue(targetCic)
                .userId("system")
                .timestamp(new Date())
                .build());
        // Ripple logic for merge (for both source and target)
        for (Item item : new Item[] {source, target}) {
            String cic = item.getCic();
            String country = item.getCool();
            // PendingAd and PendingPrice for commonCode/CRC
            pendingAdService.create(
                com.example.mec030.model.PendingAd.builder()
                    .cic(cic)
                    .commonCode(item.getCommonCode())
                    .crc(item.getCrc())
                    .effectiveDate(new java.util.Date())
                    .status(item.getCorpStatus())
                    .build()
            );
            pendingPriceService.create(
                com.example.mec030.model.PendingPrice.builder()
                    .cic(cic)
                    .commonCode(item.getCommonCode())
                    .crc(item.getCrc())
                    .effectiveDate(new java.util.Date())
                    .price(null)
                    .status(item.getCorpStatus())
                    .build()
            );
            // USItemChange or SCOPChange for SMIC/desc/status
            if ("US".equalsIgnoreCase(country)) {
                usItemChangeService.create(
                    com.example.mec030.model.USItemChange.builder()
                        .cic(cic)
                        .upc(item.getUpc())
                        .smicGroup(item.getSmicGroup())
                        .smicCategory(item.getSmicCategory())
                        .smicClazz(item.getSmicClazz())
                        .smicSclass(item.getSmicSclass())
                        .smicSsclass(item.getSmicSsclass())
                        .description(item.getMerchDesc())
                        .status(item.getCorpStatus())
                        .changeDate(new java.util.Date())
                        .changeType("MERGE")
                        .build()
                );
            } else if ("CA".equalsIgnoreCase(country)) {
                scopChangeService.create(
                    com.example.mec030.model.SCOPChange.builder()
                        .cic(cic)
                        .upc(item.getUpc())
                        .changeType("MERGE")
                        .oldValue("")
                        .newValue(targetCic)
                        .changeDate(new java.util.Date())
                        .build()
                );
            }
        }
    }

    /**
     * Change the CIC of an item and update all references.
     */
    public void changeItemCode(String oldCic, String newCic, String smicGroup, String smicCategory, String smicClazz, String smicSclass, String smicSsclass) {
        System.out.println("PF6: changeItemCode called with oldCic='" + oldCic + "', newCic='" + newCic + "'");
        System.out.println("PF6: All CICs in DB: " + itemRepository.findAll().stream().map(Item::getCic).collect(Collectors.toList()));
        if (oldCic.equals(newCic)) {
            throw new IllegalArgumentException("Old and new CIC cannot be the same");
        }
        if (itemRepository.existsByCic(newCic)) {
            throw new IllegalArgumentException("New CIC already exists");
        }
        Item item = itemRepository.findByCic(oldCic)
                .orElseThrow(() -> {
                    System.out.println("PF6: Item with CIC '" + oldCic + "' NOT FOUND in DB!");
                    return new IllegalArgumentException("Item not found");
                });
        System.out.println("PF6: Item with CIC '" + oldCic + "' found: " + item);
        // Find all items with the same UPC and update their CICs and SMIC fields
        for (Item related : itemRepository.findAllByUpc(item.getUpc())) {
            // 1. Update SMIC fields and CIC, then save the item first
            related.setCic(newCic);
            related.setSmicGroup(smicGroup);
            related.setSmicCategory(smicCategory);
            related.setSmicClazz(smicClazz);
            related.setSmicSclass(smicSclass);
            related.setSmicSsclass(smicSsclass);
            itemRepository.save(related); // Save first so child updates succeed

            // 2. Now update all child records to reference the new CIC
            itemPriceService.getPricesByCic(oldCic).forEach(price -> {
                price.setCic(newCic);
                itemPriceService.updatePrice(price.getId(), price);
            });
            itemWarehouseService.getWarehousesByCic(oldCic).forEach(wh -> {
                wh.setCic(newCic);
                itemWarehouseService.updateWarehouse(wh.getId(), wh);
            });
            itemROGService.getROGsByCic(oldCic).forEach(rog -> {
                rog.setCic(newCic);
                itemROGService.updateROG(rog.getId(), rog);
            });
            itemUPCService.getUPCsByCic(oldCic).forEach(upc -> {
                upc.setCic(newCic);
                itemUPCService.updateUPC(upc.getId(), upc);
            });

            // Audit for each affected item
            itemAuditService.createAudit(ItemAudit.builder()
                    .cic(newCic)
                    .fieldName("cic")
                    .oldValue(oldCic)
                    .newValue(newCic)
                    .userId("system")
                    .timestamp(new Date())
                    .build());
            // Ripple logic for CIC change
            String country = related.getCool();
            pendingAdService.create(
                com.example.mec030.model.PendingAd.builder()
                    .cic(newCic)
                    .commonCode(related.getCommonCode())
                    .crc(related.getCrc())
                    .effectiveDate(new java.util.Date())
                    .status(related.getCorpStatus())
                    .build()
            );
            pendingPriceService.create(
                com.example.mec030.model.PendingPrice.builder()
                    .cic(newCic)
                    .commonCode(related.getCommonCode())
                    .crc(related.getCrc())
                    .effectiveDate(new java.util.Date())
                    .price(null)
                    .status(related.getCorpStatus())
                    .build()
            );
            if ("US".equalsIgnoreCase(country)) {
                usItemChangeService.create(
                    com.example.mec030.model.USItemChange.builder()
                        .cic(newCic)
                        .upc(related.getUpc())
                        .smicGroup(smicGroup)
                        .smicCategory(smicCategory)
                        .smicClazz(smicClazz)
                        .smicSclass(smicSclass)
                        .smicSsclass(smicSsclass)
                        .description(related.getMerchDesc())
                        .status(related.getCorpStatus())
                        .changeDate(new java.util.Date())
                        .changeType("CIC_CHANGE")
                        .build()
                );
            } else if ("CA".equalsIgnoreCase(country)) {
                scopChangeService.create(
                    com.example.mec030.model.SCOPChange.builder()
                        .cic(newCic)
                        .upc(related.getUpc())
                        .changeType("CIC_CHANGE")
                        .oldValue(oldCic)
                        .newValue(newCic)
                        .changeDate(new java.util.Date())
                        .build()
                );
            }
        }
    }

    /**
     * Copy an item by CIC, excluding Buyer Number, COOL, and HACCP fields.
     * Returns a new Item object (no CIC) for use in the add form.
     */
    public Item copyItem(String sourceCic) {
        Item source = itemRepository.findByCic(sourceCic)
                .orElseThrow(() -> new IllegalArgumentException("Source item not found"));
        Item copy = Item.builder()
                // .cic intentionally omitted
                .upc("") // Clear UPC for new item
                .merchDesc(source.getMerchDesc())
                .whseDesc(source.getWhseDesc())
                .signScaleDesc(source.getSignScaleDesc())
                .internetDesc(source.getInternetDesc())
                .packDescSize(source.getPackDescSize())
                .numSize(source.getNumSize())
                .uom(source.getUom())
                .corpStatus(source.getCorpStatus())
                .itemType(source.getItemType())
                .brandCode(source.getBrandCode())
                .displayItem(source.isDisplayItem())
                .otb(source.isOtb())
                .organic(source.isOrganic())
                .healthmark(source.isHealthmark())
                .internetItem(source.isInternetItem())
                .smicGroup(source.getSmicGroup())
                .vendorCode(source.getVendorCode())
                .commonCode(source.getCommonCode())
                .crc(source.getCrc())
                .packaging(source.getPackaging())
                .ethnic(source.getEthnic())
                .seasonal(source.getSeasonal())
                .transferCharge(source.getTransferCharge())
                .tariff(source.getTariff())
                .tax(source.getTax())
                // Exclude buyer, COOL, HACCP
                // .buyer(null)
                // .cool(null)
                // .haccp(null)
                .build();
        return copy;
    }

    /**
     * Cancel item creation: delete the item and all related child records for the given CIC.
     */
    public void cancelItemCreation(String cic) {
        // Delete child records
        itemPriceService.getPricesByCic(cic).forEach(price -> itemPriceService.deletePrice(price.getId()));
        itemWarehouseService.getWarehousesByCic(cic).forEach(wh -> itemWarehouseService.deleteWarehouse(wh.getId()));
        itemROGService.getROGsByCic(cic).forEach(rog -> itemROGService.deleteROG(rog.getId()));
        itemUPCService.getUPCsByCic(cic).forEach(upc -> itemUPCService.deleteUPC(upc.getId()));
        // Delete the item
        itemRepository.findByCic(cic).ifPresent(item -> itemRepository.deleteById(item.getId()));
        // Audit
        itemAuditService.createAudit(ItemAudit.builder()
                .cic(cic)
                .fieldName("cancel")
                .oldValue("")
                .newValue("deleted")
                .userId("system")
                .timestamp(new Date())
                .build());
    }

    public void startPendingMerge(String sourceCic, String targetCic) {
        PendingWorkflow wf = PendingWorkflow.builder()
            .id(sourceCic)
            .type("MERGE")
            .targetCic(targetCic)
            .timestamp(new Date())
            .build();
        pendingWorkflowRepository.save(wf);
    }
    public void startPendingChange(String oldCic, String newCic) {
        PendingWorkflow wf = PendingWorkflow.builder()
            .id(oldCic)
            .type("CHANGE")
            .targetCic(newCic)
            .timestamp(new Date())
            .build();
        pendingWorkflowRepository.save(wf);
    }
    public void cancelPendingWorkflow(String cic) {
        pendingWorkflowRepository.deleteById(cic);
        // Audit
        itemAuditService.createAudit(ItemAudit.builder()
                .cic(cic)
                .fieldName("cancelPending")
                .oldValue("")
                .newValue("cancelled")
                .userId("system")
                .timestamp(new Date())
                .build());
    }

    public List<String> getAllVendorOrderCodes() {
        return itemRepository.findAll().stream()
            .map(Item::getVendorOrderCode)
            .filter(code -> code != null && !code.isEmpty())
            .distinct()
            .toList();
    }
} 