package testcase;

import com.example.mec030.model.Brand;
import com.example.mec030.repository.BrandRepository;
import com.example.mec030.service.BrandService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.dao.DuplicateKeyException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BrandServiceTest {
    @Mock
    private BrandRepository brandRepository;

    @InjectMocks
    private BrandService brandService;

    private Brand brand;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        brand = Brand.builder()
                .id("1")
                .brandCode("BR001")
                .brandName("Brand One")
                .build();
    }

    @Test
    void createBrand_success() {
        when(brandRepository.existsByBrandCode(brand.getBrandCode())).thenReturn(false);
        when(brandRepository.save(brand)).thenReturn(brand);
        Brand created = brandService.createBrand(brand);
        assertEquals(brand, created);
        verify(brandRepository).save(brand);
    }

    @Test
    void createBrand_duplicate() {
        when(brandRepository.existsByBrandCode(brand.getBrandCode())).thenReturn(true);
        assertThrows(DuplicateKeyException.class, () -> brandService.createBrand(brand));
        verify(brandRepository, never()).save(any());
    }

    @Test
    void getBrandByCode_found() {
        when(brandRepository.findByBrandCode("BR001")).thenReturn(Optional.of(brand));
        Optional<Brand> found = brandService.getBrandByCode("BR001");
        assertTrue(found.isPresent());
        assertEquals(brand, found.get());
    }

    @Test
    void getBrandByCode_notFound() {
        when(brandRepository.findByBrandCode("BR002")).thenReturn(Optional.empty());
        Optional<Brand> found = brandService.getBrandByCode("BR002");
        assertFalse(found.isPresent());
    }

    @Test
    void deleteBrand_success() {
        when(brandRepository.findByBrandCode("BR001")).thenReturn(Optional.of(brand));
        doNothing().when(brandRepository).deleteById("1");
        assertDoesNotThrow(() -> brandService.deleteBrand("BR001"));
        verify(brandRepository).deleteById("1");
    }

    @Test
    void deleteBrand_notFound() {
        when(brandRepository.findByBrandCode("BR002")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> brandService.deleteBrand("BR002"));
        verify(brandRepository, never()).deleteById(any());
    }
} 