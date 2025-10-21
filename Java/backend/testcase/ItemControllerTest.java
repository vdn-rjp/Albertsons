package testcase;

import com.example.mec030.controller.ItemController;
import com.example.mec030.model.Item;
import com.example.mec030.service.ItemService;
import com.example.mec030.service.ItemUPCService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ItemController.class)
class ItemControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private ItemService itemService;
    @MockBean
    private ItemUPCService itemUPCService;
    @Autowired
    private ObjectMapper objectMapper;
    private Item item;
    @BeforeEach
    void setUp() {
        item = Item.builder()
                .cic("CIC001")
                .upc("123456789012")
                .merchDesc("Test Item")
                .build();
    }
    @Test
    void getAllItems() throws Exception {
        when(itemService.getAllItems()).thenReturn(List.of(item));
        mockMvc.perform(get("/api/items"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].cic").value("CIC001"));
    }
    @Test
    void getItemByCic_found() throws Exception {
        when(itemService.getItemByCic("CIC001")).thenReturn(Optional.of(item));
        mockMvc.perform(get("/api/items/CIC001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cic").value("CIC001"));
    }
    @Test
    void getItemByCic_notFound() throws Exception {
        when(itemService.getItemByCic("CIC002")).thenReturn(Optional.empty());
        mockMvc.perform(get("/api/items/CIC002"))
                .andExpect(status().isNotFound());
    }
    @Test
    void createItem_success() throws Exception {
        when(itemService.createItem(any())).thenReturn(item);
        mockMvc.perform(post("/api/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(item)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.cic").value("CIC001"));
    }
    @Test
    void createItem_duplicate() throws Exception {
        when(itemService.createItem(any())).thenThrow(new DuplicateKeyException("CIC already exists"));
        mockMvc.perform(post("/api/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(item)))
                .andExpect(status().isConflict())
                .andExpect(content().string("CIC already exists"));
    }
    @Test
    void createItem_validationError() throws Exception {
        Item invalid = Item.builder().cic("").build();
        mockMvc.perform(post("/api/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest());
    }
    @Test
    void updateItem_success() throws Exception {
        when(itemService.updateItem(eq("CIC001"), any())).thenReturn(item);
        mockMvc.perform(put("/api/items/CIC001")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(item)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cic").value("CIC001"));
    }
    @Test
    void updateItem_notFound() throws Exception {
        when(itemService.updateItem(eq("CIC002"), any())).thenThrow(new IllegalArgumentException("Item not found"));
        mockMvc.perform(put("/api/items/CIC002")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(item)))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Item not found"));
    }
    @Test
    void deleteItem_success() throws Exception {
        doNothing().when(itemService).deleteItem("CIC001");
        mockMvc.perform(delete("/api/items/CIC001"))
                .andExpect(status().isNoContent());
    }
    @Test
    void deleteItem_notFound() throws Exception {
        doThrow(new IllegalArgumentException("Item not found")).when(itemService).deleteItem("CIC002");
        mockMvc.perform(delete("/api/items/CIC002"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Item not found"));
    }
    @Test
    void mergeItem_success() throws Exception {
        doNothing().when(itemService).mergeItem(eq("CIC001"), eq("CIC002"));
        mockMvc.perform(post("/api/items/CIC001/merge")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(Map.of("targetCic", "CIC002"))))
                .andExpect(status().isOk())
                .andExpect(content().string("\"Merge successful\""));
    }
    @Test
    void mergeItem_error() throws Exception {
        doThrow(new IllegalArgumentException("Merge error")).when(itemService).mergeItem(eq("CIC001"), eq("CIC002"));
        mockMvc.perform(post("/api/items/CIC001/merge")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(Map.of("targetCic", "CIC002"))))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Merge error"));
    }
    @Test
    void changeItemCode_success() throws Exception {
        doNothing().when(itemService).changeItemCode(anyString(), anyString(), anyString(), anyString(), anyString(), anyString(), anyString());
        mockMvc.perform(post("/api/items/CIC001/change-code")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(Map.of(
                        "newCic", "CICNEW",
                        "smicGroup", "A1",
                        "smicCategory", "001",
                        "smicClazz", "CL1",
                        "smicSclass", "SC1",
                        "smicSsclass", "SSC1"
                )))
        ).andExpect(status().isOk())
         .andExpect(content().string("\"Code change successful\""));
    }
    @Test
    void changeItemCode_error() throws Exception {
        doThrow(new IllegalArgumentException("Change code error")).when(itemService).changeItemCode(anyString(), anyString(), anyString(), anyString(), anyString(), anyString(), anyString());
        mockMvc.perform(post("/api/items/CIC001/change-code")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(Map.of(
                        "newCic", "CICNEW",
                        "smicGroup", "A1",
                        "smicCategory", "001",
                        "smicClazz", "CL1",
                        "smicSclass", "SC1",
                        "smicSsclass", "SSC1"
                )))
        ).andExpect(status().isBadRequest())
         .andExpect(content().string("Change code error"));
    }
    @Test
    void copyItem_success() throws Exception {
        when(itemService.copyItem("CIC001")).thenReturn(item);
        mockMvc.perform(post("/api/items/CIC001/copy"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cic").value("CIC001"));
    }
    @Test
    void copyItem_notFound() throws Exception {
        when(itemService.copyItem("CIC002")).thenThrow(new IllegalArgumentException("Item not found"));
        mockMvc.perform(post("/api/items/CIC002/copy"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Item not found"));
    }
    @Test
    void cancelItemCreation_success() throws Exception {
        doNothing().when(itemService).cancelItemCreation("CIC001");
        mockMvc.perform(post("/api/items/CIC001/cancel"))
                .andExpect(status().isOk())
                .andExpect(content().string("\"Item and related records deleted\""));
    }
    @Test
    void cancelItemCreation_error() throws Exception {
        doThrow(new RuntimeException("Cancel error")).when(itemService).cancelItemCreation("CIC001");
        mockMvc.perform(post("/api/items/CIC001/cancel"))
                .andExpect(status().isInternalServerError())
                .andExpect(content().string("Cancel error"));
    }
    @Test
    void cancelPendingWorkflow_success() throws Exception {
        doNothing().when(itemService).cancelPendingWorkflow("CIC001");
        mockMvc.perform(post("/api/items/CIC001/cancel-pending"))
                .andExpect(status().isOk())
                .andExpect(content().string("\"Pending merge/change cancelled\""));
    }
    @Test
    void cancelPendingWorkflow_error() throws Exception {
        doThrow(new RuntimeException("Cancel pending error")).when(itemService).cancelPendingWorkflow("CIC001");
        mockMvc.perform(post("/api/items/CIC001/cancel-pending"))
                .andExpect(status().isInternalServerError())
                .andExpect(content().string("Cancel pending error"));
    }
    @Test
    void getAllVendorOrderCodes() throws Exception {
        when(itemService.getAllVendorOrderCodes()).thenReturn(List.of("VOC001", "VOC002"));
        mockMvc.perform(get("/api/items/vendorordercodes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]").value("VOC001"));
    }
    @Test
    void pf2NutritionalInfo_notImplemented() throws Exception {
        mockMvc.perform(post("/api/items/pf2-nutritional-info"))
                .andExpect(status().isNotImplemented())
                .andExpect(content().string("PF2 Nutritional F/M (MEC280) not implemented."));
    }
} 