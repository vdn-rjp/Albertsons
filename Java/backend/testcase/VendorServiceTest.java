package testcase;

import com.example.mec030.model.Vendor;
import com.example.mec030.repository.VendorRepository;
import com.example.mec030.service.VendorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.dao.DuplicateKeyException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class VendorServiceTest {
    @Mock
    private VendorRepository vendorRepository;

    @InjectMocks
    private VendorService vendorService;

    private Vendor vendor;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        vendor = Vendor.builder()
                .id("1")
                .vendorCode("V001")
                .name("Vendor One")
                .build();
    }

    @Test
    void createVendor_success() {
        when(vendorRepository.existsByVendorCode(vendor.getVendorCode())).thenReturn(false);
        when(vendorRepository.save(vendor)).thenReturn(vendor);
        Vendor created = vendorService.createVendor(vendor);
        assertEquals(vendor, created);
        verify(vendorRepository).save(vendor);
    }

    @Test
    void createVendor_duplicate() {
        when(vendorRepository.existsByVendorCode(vendor.getVendorCode())).thenReturn(true);
        assertThrows(DuplicateKeyException.class, () -> vendorService.createVendor(vendor));
        verify(vendorRepository, never()).save(any());
    }

    @Test
    void getVendorByCode_found() {
        when(vendorRepository.findByVendorCode("V001")).thenReturn(Optional.of(vendor));
        Optional<Vendor> found = vendorService.getVendorByCode("V001");
        assertTrue(found.isPresent());
        assertEquals(vendor, found.get());
    }

    @Test
    void getVendorByCode_notFound() {
        when(vendorRepository.findByVendorCode("V002")).thenReturn(Optional.empty());
        Optional<Vendor> found = vendorService.getVendorByCode("V002");
        assertFalse(found.isPresent());
    }

    @Test
    void updateVendor_success() {
        Vendor updated = Vendor.builder().id("1").vendorCode("V001").name("Updated").build();
        when(vendorRepository.findByVendorCode("V001")).thenReturn(Optional.of(vendor));
        when(vendorRepository.save(updated)).thenReturn(updated);
        Vendor result = vendorService.updateVendor("V001", updated);
        assertEquals(updated, result);
        verify(vendorRepository).save(updated);
    }

    @Test
    void updateVendor_notFound() {
        Vendor updated = Vendor.builder().id("1").vendorCode("V001").name("Updated").build();
        when(vendorRepository.findByVendorCode("V001")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> vendorService.updateVendor("V001", updated));
        verify(vendorRepository, never()).save(any());
    }

    @Test
    void deleteVendor_success() {
        when(vendorRepository.findByVendorCode("V001")).thenReturn(Optional.of(vendor));
        doNothing().when(vendorRepository).deleteById("1");
        assertDoesNotThrow(() -> vendorService.deleteVendor("V001"));
        verify(vendorRepository).deleteById("1");
    }

    @Test
    void deleteVendor_notFound() {
        when(vendorRepository.findByVendorCode("V002")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> vendorService.deleteVendor("V002"));
        verify(vendorRepository, never()).deleteById(any());
    }
} 