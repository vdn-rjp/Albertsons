package testcase;

import com.example.mec030.controller.BrandController;
import com.example.mec030.model.Brand;
import com.example.mec030.service.BrandService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import java.util.List;
import java.util.Optional;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(BrandController.class)
class BrandControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private BrandService brandService;
    @Autowired
    private ObjectMapper objectMapper;
    private Brand brand;
    @BeforeEach
    void setUp() {
        brand = Brand.builder()
                .id("1")
                .brandCode("BR001")
                .brandName("Brand One")
                .build();
    }
    @Test
    void getAllBrands() throws Exception {
        when(brandService.getAllBrands()).thenReturn(List.of(brand));
        mockMvc.perform(get("/api/brands"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].brandCode").value("BR001"));
    }
    @Test
    void getBrandByCode_found() throws Exception {
        when(brandService.getBrandByCode("BR001")).thenReturn(Optional.of(brand));
        mockMvc.perform(get("/api/brands/BR001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.brandCode").value("BR001"));
    }
    @Test
    void getBrandByCode_notFound() throws Exception {
        when(brandService.getBrandByCode("BR002")).thenReturn(Optional.empty());
        mockMvc.perform(get("/api/brands/BR002"))
                .andExpect(status().isNotFound());
    }
    @Test
    void createBrand_success() throws Exception {
        when(brandService.createBrand(any())).thenReturn(brand);
        mockMvc.perform(post("/api/brands")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(brand)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.brandCode").value("BR001"));
    }
    @Test
    void createBrand_duplicate() throws Exception {
        when(brandService.createBrand(any())).thenThrow(new DuplicateKeyException("Brand code already exists"));
        mockMvc.perform(post("/api/brands")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(brand)))
                .andExpect(status().isConflict())
                .andExpect(content().string("Brand code already exists"));
    }
    @Test
    void updateBrand_success() throws Exception {
        when(brandService.updateBrand(eq("BR001"), any())).thenReturn(brand);
        mockMvc.perform(put("/api/brands/BR001")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(brand)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.brandCode").value("BR001"));
    }
    @Test
    void updateBrand_notFound() throws Exception {
        when(brandService.updateBrand(eq("BR002"), any())).thenThrow(new IllegalArgumentException("Brand not found"));
        mockMvc.perform(put("/api/brands/BR002")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(brand)))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Brand not found"));
    }
    @Test
    void deleteBrand_success() throws Exception {
        doNothing().when(brandService).deleteBrand("BR001");
        mockMvc.perform(delete("/api/brands/BR001"))
                .andExpect(status().isNoContent());
    }
    @Test
    void deleteBrand_notFound() throws Exception {
        doThrow(new IllegalArgumentException("Brand not found")).when(brandService).deleteBrand("BR002");
        mockMvc.perform(delete("/api/brands/BR002"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Brand not found"));
    }
    @Test
    void createBrand_validationError() throws Exception {
        Brand invalid = Brand.builder().brandCode("").brandName("").build();
        mockMvc.perform(post("/api/brands")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.brandCode").exists())
                .andExpect(jsonPath("$.brandName").exists());
    }
} 