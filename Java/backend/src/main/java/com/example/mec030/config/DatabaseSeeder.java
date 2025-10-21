package com.example.mec030.config;

import com.example.mec030.model.*;
import com.example.mec030.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.Arrays;
import java.util.Date;
import org.springframework.beans.factory.annotation.Autowired;
import javax.annotation.PostConstruct;

/**
 * Drops and reseeds the MongoDB database with predefined data on startup.
 */
@Component
public class DatabaseSeeder implements CommandLineRunner {
    private final ItemRepository itemRepository;
    private final BrandRepository brandRepository;
    private final ItemTypeRepository itemTypeRepository;
    private final SMICRepository smicRepository;
    private final VendorRepository vendorRepository;
    private final ItemPriceRepository itemPriceRepository;
    private final ItemWarehouseRepository itemWarehouseRepository;
    private final ItemROGRepository itemROGRepository;
    private final ItemUPCRepository itemUPCRepository;
    private final ItemAuditRepository itemAuditRepository;
    private final TaxCodeRepository taxCodeRepository;
    private final UOMRepository uomRepository;
    private final COOLRepository coolRepository;
    private final TransferChargeCodeRepository transferChargeCodeRepository;
    private final TariffCodeRepository tariffCodeRepository;
    private final PackagingTypeRepository packagingTypeRepository;
    private final EthnicTypeRepository ethnicTypeRepository;
    private final SeasonalTypeRepository seasonalTypeRepository;
    private final CommonCodeRepository commonCodeRepository;
    private final CRCRepository crcRepository;
    @Autowired
    private CommonCostCodeRepository commonCostCodeRepository;

    public DatabaseSeeder(ItemRepository itemRepository,
                         BrandRepository brandRepository,
                         ItemTypeRepository itemTypeRepository,
                         SMICRepository smicRepository,
                         VendorRepository vendorRepository,
                         ItemPriceRepository itemPriceRepository,
                         ItemWarehouseRepository itemWarehouseRepository,
                         ItemROGRepository itemROGRepository,
                         ItemUPCRepository itemUPCRepository,
                         ItemAuditRepository itemAuditRepository,
                         TaxCodeRepository taxCodeRepository,
                         UOMRepository uomRepository,
                         COOLRepository coolRepository,
                         TransferChargeCodeRepository transferChargeCodeRepository,
                         TariffCodeRepository tariffCodeRepository,
                         PackagingTypeRepository packagingTypeRepository,
                         EthnicTypeRepository ethnicTypeRepository,
                         SeasonalTypeRepository seasonalTypeRepository,
                         CommonCodeRepository commonCodeRepository,
                         CRCRepository crcRepository) {
        this.itemRepository = itemRepository;
        this.brandRepository = brandRepository;
        this.itemTypeRepository = itemTypeRepository;
        this.smicRepository = smicRepository;
        this.vendorRepository = vendorRepository;
        this.itemPriceRepository = itemPriceRepository;
        this.itemWarehouseRepository = itemWarehouseRepository;
        this.itemROGRepository = itemROGRepository;
        this.itemUPCRepository = itemUPCRepository;
        this.itemAuditRepository = itemAuditRepository;
        this.taxCodeRepository = taxCodeRepository;
        this.uomRepository = uomRepository;
        this.coolRepository = coolRepository;
        this.transferChargeCodeRepository = transferChargeCodeRepository;
        this.tariffCodeRepository = tariffCodeRepository;
        this.packagingTypeRepository = packagingTypeRepository;
        this.ethnicTypeRepository = ethnicTypeRepository;
        this.seasonalTypeRepository = seasonalTypeRepository;
        this.commonCodeRepository = commonCodeRepository;
        this.crcRepository = crcRepository;
    }

    @Override
    public void run(String... args) {
        // Drop all collections
        itemRepository.deleteAll();
        brandRepository.deleteAll();
        itemTypeRepository.deleteAll();
        smicRepository.deleteAll();
        vendorRepository.deleteAll();
        itemPriceRepository.deleteAll();
        itemWarehouseRepository.deleteAll();
        itemROGRepository.deleteAll();
        itemUPCRepository.deleteAll();
        itemAuditRepository.deleteAll();
        taxCodeRepository.deleteAll();
        uomRepository.deleteAll();
        coolRepository.deleteAll();
        transferChargeCodeRepository.deleteAll();
        tariffCodeRepository.deleteAll();
        packagingTypeRepository.deleteAll();
        ethnicTypeRepository.deleteAll();
        seasonalTypeRepository.deleteAll();
        commonCodeRepository.deleteAll();
        crcRepository.deleteAll();

        // Seed Brands
        Brand brand1 = Brand.builder().brandCode("BR001").brandName("Brand One").build();
        Brand brand2 = Brand.builder().brandCode("BR002").brandName("Brand Two").build();
        brandRepository.saveAll(Arrays.asList(brand1, brand2));

        // Seed ItemTypes
        ItemType type1 = ItemType.builder().itemType("001").description("Type One").build();
        ItemType type2 = ItemType.builder().itemType("002").description("Type Two").build();
        itemTypeRepository.saveAll(Arrays.asList(type1, type2));

        // Seed SMICs
        SMIC smic1 = SMIC.builder().group("A1").category("C1").clazz("CL1").sclass("SC1").ssclass("SSC1").description("SMIC One").build();
        SMIC smic2 = SMIC.builder().group("B2").category("C2").clazz("CL2").sclass("SC2").ssclass("SSC2").description("SMIC Two").build();
        smicRepository.saveAll(Arrays.asList(smic1, smic2));

        // Seed Vendors
        Vendor vendor1 = Vendor.builder().vendorCode("V001").name("Vendor One").build();
        Vendor vendor2 = Vendor.builder().vendorCode("V002").name("Vendor Two").build();
        vendorRepository.saveAll(Arrays.asList(vendor1, vendor2));

        // Seed CommonCodes
        CommonCode cc1 = CommonCode.builder().commonCode("CC001").description("Common Code 1").build();
        CommonCode cc2 = CommonCode.builder().commonCode("CC002").description("Common Code 2").build();
        commonCodeRepository.saveAll(Arrays.asList(cc1, cc2));

        // Seed CRCs
        CRC crc1 = CRC.builder().crc("CRC001").description("CRC Code 1").build();
        CRC crc2 = CRC.builder().crc("CRC002").description("CRC Code 2").build();
        crcRepository.saveAll(Arrays.asList(crc1, crc2));

        // Seed CommonCostCodes
        if (commonCostCodeRepository.count() == 0) {
            commonCostCodeRepository.save(CommonCostCode.builder().costCode("1001").description("Standard Cost").build());
            commonCostCodeRepository.save(CommonCostCode.builder().costCode("1002").description("Promotional Cost").build());
            commonCostCodeRepository.save(CommonCostCode.builder().costCode("1003").description("Seasonal Cost").build());
        }

        // Seed Items
        Item item1 = Item.builder()
                .cic("12345678")
                .upc("012345678905")
                .smicGroup("A1")
                .smicCategory("C1")
                .smicClazz("CL1")
                .smicSclass("SC1")
                .smicSsclass("SSC1")
                .merchDesc("Sample Item 1")
                .whseDesc("Warehouse Desc 1")
                .signScaleDesc("Sign/Scale Desc 1")
                .internetDesc("Internet Desc 1")
                .corpStatus("V")
                .statusDate(new Date())
                .newDate(new Date())
                .buyer("01")
                .itemType("001")
                .brandCode("BR001")
                .displayItem(true)
                .otb(false)
                .organic(false)
                .healthmark(false)
                .internetItem(true)
                .vendorCode("V001")
                .commonCode("CC001")
                .crc("CRC001")
                .packDescSize("12x500ml")
                .numSize("12")
                .uom("EA")
                .tax("GST")
                .cool("US")
                .packaging("PKG01")
                .ethnic("ETH01")
                .seasonal("SEA01")
                .transferCharge("TCC01")
                .tariff("TAR01")
                .vendorOrderCode("VOC001")
                .commonCostCode("1001")
                .build();

        Item item2 = Item.builder()
                .cic("87654321")
                .upc("098765432109")
                .smicGroup("B2")
                .smicCategory("C2")
                .smicClazz("CL2")
                .smicSclass("SC2")
                .smicSsclass("SSC2")
                .merchDesc("Sample Item 2")
                .whseDesc("Warehouse Desc 2")
                .signScaleDesc("Sign/Scale Desc 2")
                .internetDesc("Internet Desc 2")
                .corpStatus("N")
                .statusDate(new Date())
                .newDate(new Date())
                .buyer("02")
                .itemType("002")
                .brandCode("BR002")
                .displayItem(false)
                .otb(true)
                .organic(true)
                .healthmark(true)
                .internetItem(false)
                .vendorCode("V002")
                .commonCode("CC002")
                .crc("CRC002")
                .packDescSize("6x1L")
                .numSize("6")
                .uom("KG")
                .tax("PST")
                .cool("CA")
                .packaging("PKG02")
                .ethnic("ETH02")
                .seasonal("SEA02")
                .transferCharge("TCC02")
                .tariff("TAR02")
                .vendorOrderCode("VOC002")
                .commonCostCode("1002")
                .build();

        // Merge test pair 1 (same vendorCode, itemType, brandCode)
        Item mergeTestA1 = Item.builder()
            .cic("11110001")
            .upc("111100010001")
            .smicGroup("A1").smicCategory("C1").smicClazz("CL1").smicSclass("SC1").smicSsclass("SSC1")
            .merchDesc("Merge Test Item A1")
            .whseDesc("Warehouse Desc A1")
            .signScaleDesc("Sign/Scale Desc A1")
            .internetDesc("Internet Desc A1")
            .corpStatus("V")
            .statusDate(new Date()).newDate(new Date())
            .buyer("01")
            .itemType("001")
            .brandCode("BR001")
            .displayItem(true).otb(false).organic(false).healthmark(false).internetItem(true)
            .vendorCode("V001")
            .commonCode("CC001").crc("CRC001")
            .packDescSize("6x750ml").numSize("6").uom("EA").tax("GST").cool("US")
            .packaging("PKG01").ethnic("ETH01").seasonal("SEA01").transferCharge("TCC01").tariff("TAR01")
            .vendorOrderCode("VOC001").commonCostCode("1001")
            .build();
        Item mergeTestA2 = Item.builder()
            .cic("11110002")
            .upc("111100020002")
            .smicGroup("A1").smicCategory("C1").smicClazz("CL1").smicSclass("SC1").smicSsclass("SSC1")
            .merchDesc("Merge Test Item A2")
            .whseDesc("Warehouse Desc A2")
            .signScaleDesc("Sign/Scale Desc A2")
            .internetDesc("Internet Desc A2")
            .corpStatus("V")
            .statusDate(new Date()).newDate(new Date())
            .buyer("01")
            .itemType("001")
            .brandCode("BR001")
            .displayItem(false).otb(true).organic(true).healthmark(false).internetItem(false)
            .vendorCode("V001")
            .commonCode("CC001").crc("CRC001")
            .packDescSize("12x1L").numSize("12").uom("EA").tax("GST").cool("US")
            .packaging("PKG01").ethnic("ETH01").seasonal("SEA01").transferCharge("TCC01").tariff("TAR01")
            .vendorOrderCode("VOC001").commonCostCode("1001")
            .build();

        // Merge test pair 2 (same vendorCode, itemType, brandCode)
        Item mergeTestB1 = Item.builder()
            .cic("22220001")
            .upc("222200010001")
            .smicGroup("B2").smicCategory("C2").smicClazz("CL2").smicSclass("SC2").smicSsclass("SSC2")
            .merchDesc("Merge Test Item B1")
            .whseDesc("Warehouse Desc B1")
            .signScaleDesc("Sign/Scale Desc B1")
            .internetDesc("Internet Desc B1")
            .corpStatus("N")
            .statusDate(new Date()).newDate(new Date())
            .buyer("02")
            .itemType("002")
            .brandCode("BR002")
            .displayItem(true).otb(false).organic(false).healthmark(true).internetItem(true)
            .vendorCode("V002")
            .commonCode("CC002").crc("CRC002")
            .packDescSize("24x500ml").numSize("24").uom("KG").tax("PST").cool("CA")
            .packaging("PKG02").ethnic("ETH02").seasonal("SEA02").transferCharge("TCC02").tariff("TAR02")
            .vendorOrderCode("VOC002").commonCostCode("1002")
            .build();
        Item mergeTestB2 = Item.builder()
            .cic("22220002")
            .upc("222200020002")
            .smicGroup("B2").smicCategory("C2").smicClazz("CL2").smicSclass("SC2").smicSsclass("SSC2")
            .merchDesc("Merge Test Item B2")
            .whseDesc("Warehouse Desc B2")
            .signScaleDesc("Sign/Scale Desc B2")
            .internetDesc("Internet Desc B2")
            .corpStatus("N")
            .statusDate(new Date()).newDate(new Date())
            .buyer("02")
            .itemType("002")
            .brandCode("BR002")
            .displayItem(false).otb(true).organic(true).healthmark(false).internetItem(false)
            .vendorCode("V002")
            .commonCode("CC002").crc("CRC002")
            .packDescSize("6x2L").numSize("6").uom("KG").tax("PST").cool("CA")
            .packaging("PKG02").ethnic("ETH02").seasonal("SEA02").transferCharge("TCC02").tariff("TAR02")
            .vendorOrderCode("VOC002").commonCostCode("1002")
            .build();

        itemRepository.saveAll(Arrays.asList(item1, item2, mergeTestA1, mergeTestA2, mergeTestB1, mergeTestB2));

        // Seed ItemPrices
        ItemPrice price1 = ItemPrice.builder()
                .cic("12345678")
                .price(9.99)
                .effectiveDate(new Date())
                .status("Active")
                .build();
        ItemPrice price2 = ItemPrice.builder()
                .cic("87654321")
                .price(19.99)
                .effectiveDate(new Date())
                .status("Active")
                .build();
        itemPriceRepository.saveAll(Arrays.asList(price1, price2));

        // Seed ItemWarehouses
        ItemWarehouse wh1 = ItemWarehouse.builder()
                .cic("12345678")
                .warehouseCode("WH01")
                .quantity(100)
                .status("InStock")
                .build();
        ItemWarehouse wh2 = ItemWarehouse.builder()
                .cic("87654321")
                .warehouseCode("WH02")
                .quantity(50)
                .status("InStock")
                .build();
        itemWarehouseRepository.saveAll(Arrays.asList(wh1, wh2));

        // Seed ItemROGs
        ItemROG rog1 = ItemROG.builder()
                .cic("12345678")
                .rogCode("ROG01")
                .status("Active")
                .description("Retail Group 1")
                .build();
        ItemROG rog2 = ItemROG.builder()
                .cic("87654321")
                .rogCode("ROG02")
                .status("Active")
                .description("Retail Group 2")
                .build();
        itemROGRepository.saveAll(Arrays.asList(rog1, rog2));

        // Seed ItemUPCs
        ItemUPC upc1 = ItemUPC.builder()
                .cic("12345678")
                .upc("012345678905")
                .status("Active")
                .description("Primary UPC for Item 1")
                .type("PRIMARY")
                .build();
        ItemUPC upc2 = ItemUPC.builder()
                .cic("87654321")
                .upc("098765432109")
                .status("Active")
                .description("Primary UPC for Item 2")
                .type("PRIMARY")
                .build();
        // Optionally, seed a LAC UPC example
        ItemUPC lacUpc = ItemUPC.builder()
                .cic("12345678")
                .upc("LAC00000001")
                .status("Active")
                .description("Sample LAC UPC for Item 1")
                .type("LAC")
                .build();
        itemUPCRepository.saveAll(Arrays.asList(upc1, upc2, lacUpc));

        // Seed ItemAudits
        ItemAudit audit1 = ItemAudit.builder()
                .cic("12345678")
                .fieldName("merchDesc")
                .oldValue("Sample Item 1")
                .newValue("Sample Item 1 Updated")
                .userId("admin")
                .timestamp(new Date())
                .build();
        ItemAudit audit2 = ItemAudit.builder()
                .cic("87654321")
                .fieldName("corpStatus")
                .oldValue("N")
                .newValue("V")
                .userId("admin")
                .timestamp(new Date())
                .build();
        itemAuditRepository.saveAll(Arrays.asList(audit1, audit2));

        // Seed TaxCodes
        TaxCode tax1 = TaxCode.builder().code("GST").description("Goods and Services Tax").type("GST/HST").build();
        TaxCode tax2 = TaxCode.builder().code("PST").description("Provincial Sales Tax").type("Provincial").build();
        taxCodeRepository.saveAll(Arrays.asList(tax1, tax2));

        // Seed UOMs
        UOM uom1 = UOM.builder().code("EA").description("Each").build();
        UOM uom2 = UOM.builder().code("KG").description("Kilogram").build();
        uomRepository.saveAll(Arrays.asList(uom1, uom2));

        // Seed COOLs
        COOL cool1 = COOL.builder().code("US").description("United States").build();
        COOL cool2 = COOL.builder().code("CA").description("Canada").build();
        coolRepository.saveAll(Arrays.asList(cool1, cool2));

        // Seed TransferChargeCodes
        TransferChargeCode tcc1 = TransferChargeCode.builder().code("TCC01").description("Transfer Charge 1").build();
        TransferChargeCode tcc2 = TransferChargeCode.builder().code("TCC02").description("Transfer Charge 2").build();
        transferChargeCodeRepository.saveAll(Arrays.asList(tcc1, tcc2));

        // Seed TariffCodes
        TariffCode tariff1 = TariffCode.builder().code("TAR01").description("Tariff Code 1").build();
        TariffCode tariff2 = TariffCode.builder().code("TAR02").description("Tariff Code 2").build();
        tariffCodeRepository.saveAll(Arrays.asList(tariff1, tariff2));

        // Seed PackagingTypes
        PackagingType pack1 = PackagingType.builder().code("PKG01").description("Packaging Type 1").build();
        PackagingType pack2 = PackagingType.builder().code("PKG02").description("Packaging Type 2").build();
        packagingTypeRepository.saveAll(Arrays.asList(pack1, pack2));

        // Seed EthnicTypes
        EthnicType eth1 = EthnicType.builder().code("ETH01").description("Ethnic Type 1").build();
        EthnicType eth2 = EthnicType.builder().code("ETH02").description("Ethnic Type 2").build();
        ethnicTypeRepository.saveAll(Arrays.asList(eth1, eth2));

        // Seed SeasonalTypes
        SeasonalType sea1 = SeasonalType.builder().code("SEA01").description("Seasonal Type 1").build();
        SeasonalType sea2 = SeasonalType.builder().code("SEA02").description("Seasonal Type 2").build();
        seasonalTypeRepository.saveAll(Arrays.asList(sea1, sea2));
    }
} 