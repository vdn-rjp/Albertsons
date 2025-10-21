package testcase;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ItemRippleIntegrationTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;

    private static String cic;
    private static String cic2;

    @Test
    @Order(1)
    void createItem() throws Exception {
        Map<String, Object> item = Map.of(
            "upc", "123456789012",
            "merchDesc", "Test Item",
            "whseDesc", "Warehouse Desc",
            "signScaleDesc", "Sign Desc",
            "internetDesc", "Internet Desc",
            "packDescSize", "12x500ml",
            "numSize", "12",
            "uom", "EA",
            "corpStatus", "V",
            "itemType", "001",
            "brandCode", "BR001",
            "displayItem", true,
            "otb", false,
            "organic", false,
            "healthmark", false,
            "internetItem", false,
            "smicGroup", "A1",
            "smicCategory", "C1",
            "smicClazz", "CL1",
            "smicSclass", "SC1",
            "smicSsclass", "SSC1",
            "vendorCode", "V001",
            "tax", "GST",
            "cool", "US",
            "commonCode", "1001",
            "commonCostCode", "2001",
            "crc", "CRC01",
            "packaging", "BOX",
            "ethnic", "ETH01",
            "seasonal", "SEAS01",
            "transferCharge", "TCC01",
            "tariff", "TAR01",
            "vendorOrderCode", "VOC001"
        );
        MvcResult result = mockMvc.perform(post("/api/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(item)))
            .andExpect(status().isOk())
            .andReturn();
        Map<String, Object> created = objectMapper.readValue(result.getResponse().getContentAsString(), Map.class);
        cic = (String) created.get("cic");
        assertThat(cic).isNotNull();
    }

    @Test
    @Order(2)
    void updateItemTriggersRipple() throws Exception {
        Map<String, Object> update = Map.of(
            "upc", "123456789012",
            "merchDesc", "Test Item Updated",
            "whseDesc", "Warehouse Desc",
            "signScaleDesc", "Sign Desc",
            "internetDesc", "Internet Desc",
            "packDescSize", "12x500ml",
            "numSize", "12",
            "uom", "EA",
            "corpStatus", "D",
            "itemType", "001",
            "brandCode", "BR001",
            "displayItem", true,
            "otb", false,
            "organic", false,
            "healthmark", false,
            "internetItem", false,
            "smicGroup", "A1",
            "smicCategory", "C1",
            "smicClazz", "CL1",
            "smicSclass", "SC1",
            "smicSsclass", "SSC1",
            "vendorCode", "V001",
            "tax", "GST",
            "cool", "US",
            "commonCode", "1002",
            "commonCostCode", "2002",
            "crc", "CRC02",
            "packaging", "BOX",
            "ethnic", "ETH01",
            "seasonal", "SEAS01",
            "transferCharge", "TCC01",
            "tariff", "TAR01",
            "vendorOrderCode", "VOC001"
        );
        mockMvc.perform(put("/api/items/" + cic)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(update)))
            .andExpect(status().isOk());
    }

    @Test
    @Order(3)
    void createSecondItemForMerge() throws Exception {
        Map<String, Object> item = Map.of(
            "upc", "987654321098",
            "merchDesc", "Test Item 2",
            "whseDesc", "Warehouse Desc",
            "signScaleDesc", "Sign Desc",
            "internetDesc", "Internet Desc",
            "packDescSize", "12x500ml",
            "numSize", "12",
            "uom", "EA",
            "corpStatus", "V",
            "itemType", "001",
            "brandCode", "BR001",
            "displayItem", true,
            "otb", false,
            "organic", false,
            "healthmark", false,
            "internetItem", false,
            "smicGroup", "A1",
            "smicCategory", "C1",
            "smicClazz", "CL1",
            "smicSclass", "SC1",
            "smicSsclass", "SSC1",
            "vendorCode", "V001",
            "tax", "GST",
            "cool", "US",
            "commonCode", "1003",
            "commonCostCode", "2003",
            "crc", "CRC03",
            "packaging", "BOX",
            "ethnic", "ETH01",
            "seasonal", "SEAS01",
            "transferCharge", "TCC01",
            "tariff", "TAR01",
            "vendorOrderCode", "VOC002"
        );
        MvcResult result = mockMvc.perform(post("/api/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(item)))
            .andExpect(status().isOk())
            .andReturn();
        Map<String, Object> created = objectMapper.readValue(result.getResponse().getContentAsString(), Map.class);
        cic2 = (String) created.get("cic");
        assertThat(cic2).isNotNull();
    }

    @Test
    @Order(4)
    void mergeItemsTriggersRipple() throws Exception {
        mockMvc.perform(post("/api/items/" + cic + "/merge")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(Map.of("targetCic", cic2))))
            .andExpect(status().isOk());
    }

    @Test
    @Order(5)
    void changeCicTriggersRipple() throws Exception {
        mockMvc.perform(post("/api/items/" + cic2 + "/change-code")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(Map.of(
                    "newCic", cic2 + "X",
                    "smicGroup", "A1",
                    "smicCategory", "C1",
                    "smicClazz", "CL1",
                    "smicSclass", "SC1",
                    "smicSsclass", "SSC1"
                ))))
            .andExpect(status().isOk());
    }

    @Test
    @Order(6)
    void verifyRipples() throws Exception {
        // Check PendingAd
        MvcResult adResult = mockMvc.perform(get("/api/pendingad/cic/" + cic2 + "X"))
            .andExpect(status().isOk()).andReturn();
        String adJson = adResult.getResponse().getContentAsString();
        assertThat(adJson).contains("commonCode");
        // Check PendingPrice
        MvcResult priceResult = mockMvc.perform(get("/api/pendingprice/cic/" + cic2 + "X"))
            .andExpect(status().isOk()).andReturn();
        String priceJson = priceResult.getResponse().getContentAsString();
        assertThat(priceJson).contains("commonCode");
        // Check USItemChange
        MvcResult uschgResult = mockMvc.perform(get("/api/usitemchange/cic/" + cic2 + "X"))
            .andExpect(status().isOk()).andReturn();
        String uschgJson = uschgResult.getResponse().getContentAsString();
        assertThat(uschgJson).contains("changeType");
    }
} 