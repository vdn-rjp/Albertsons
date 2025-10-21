package testcase;

import com.example.mec030.model.UOM;
import com.example.mec030.repository.UOMRepository;
import com.example.mec030.service.UOMService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.dao.DuplicateKeyException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UOMServiceTest {
    @Mock
    private UOMRepository uomRepository;

    @InjectMocks
    private UOMService uomService;

    private UOM uom;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        uom = UOM.builder()
                .id("1")
                .code("EA")
                .description("Each")
                .build();
    }

    @Test
    void createUOM_success() {
        when(uomRepository.existsByCode(uom.getCode())).thenReturn(false);
        when(uomRepository.save(uom)).thenReturn(uom);
        UOM created = uomService.createUOM(uom);
        assertEquals(uom, created);
        verify(uomRepository).save(uom);
    }

    @Test
    void createUOM_duplicate() {
        when(uomRepository.existsByCode(uom.getCode())).thenReturn(true);
        assertThrows(DuplicateKeyException.class, () -> uomService.createUOM(uom));
        verify(uomRepository, never()).save(any());
    }

    @Test
    void getUOMByCode_found() {
        when(uomRepository.findByCode("EA")).thenReturn(Optional.of(uom));
        Optional<UOM> found = uomService.getUOMByCode("EA");
        assertTrue(found.isPresent());
        assertEquals(uom, found.get());
    }

    @Test
    void getUOMByCode_notFound() {
        when(uomRepository.findByCode("KG")).thenReturn(Optional.empty());
        Optional<UOM> found = uomService.getUOMByCode("KG");
        assertFalse(found.isPresent());
    }

    @Test
    void updateUOM_success() {
        UOM updated = UOM.builder().id("1").code("EA").description("Updated").build();
        when(uomRepository.findByCode("EA")).thenReturn(Optional.of(uom));
        when(uomRepository.save(updated)).thenReturn(updated);
        UOM result = uomService.updateUOM("EA", updated);
        assertEquals(updated, result);
        verify(uomRepository).save(updated);
    }

    @Test
    void updateUOM_notFound() {
        UOM updated = UOM.builder().id("1").code("EA").description("Updated").build();
        when(uomRepository.findByCode("EA")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> uomService.updateUOM("EA", updated));
        verify(uomRepository, never()).save(any());
    }

    @Test
    void deleteUOM_success() {
        when(uomRepository.findByCode("EA")).thenReturn(Optional.of(uom));
        doNothing().when(uomRepository).deleteById("1");
        assertDoesNotThrow(() -> uomService.deleteUOM("EA"));
        verify(uomRepository).deleteById("1");
    }

    @Test
    void deleteUOM_notFound() {
        when(uomRepository.findByCode("KG")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> uomService.deleteUOM("KG"));
        verify(uomRepository, never()).deleteById(any());
    }
} 