package testcase;

import com.example.mec030.model.PackagingType;
import com.example.mec030.repository.PackagingTypeRepository;
import com.example.mec030.service.PackagingTypeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.dao.DuplicateKeyException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PackagingTypeServiceTest {
    @Mock
    private PackagingTypeRepository packagingTypeRepository;

    @InjectMocks
    private PackagingTypeService packagingTypeService;

    private PackagingType packagingType;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        packagingType = PackagingType.builder()
                .id("1")
                .code("BOX")
                .description("Box Packaging")
                .build();
    }

    @Test
    void createPackagingType_success() {
        when(packagingTypeRepository.existsByCode(packagingType.getCode())).thenReturn(false);
        when(packagingTypeRepository.save(packagingType)).thenReturn(packagingType);
        PackagingType created = packagingTypeService.createPackagingType(packagingType);
        assertEquals(packagingType, created);
        verify(packagingTypeRepository).save(packagingType);
    }

    @Test
    void createPackagingType_duplicate() {
        when(packagingTypeRepository.existsByCode(packagingType.getCode())).thenReturn(true);
        assertThrows(DuplicateKeyException.class, () -> packagingTypeService.createPackagingType(packagingType));
        verify(packagingTypeRepository, never()).save(any());
    }

    @Test
    void getPackagingTypeByCode_found() {
        when(packagingTypeRepository.findByCode("BOX")).thenReturn(Optional.of(packagingType));
        Optional<PackagingType> found = packagingTypeService.getPackagingTypeByCode("BOX");
        assertTrue(found.isPresent());
        assertEquals(packagingType, found.get());
    }

    @Test
    void getPackagingTypeByCode_notFound() {
        when(packagingTypeRepository.findByCode("BAG")).thenReturn(Optional.empty());
        Optional<PackagingType> found = packagingTypeService.getPackagingTypeByCode("BAG");
        assertFalse(found.isPresent());
    }

    @Test
    void updatePackagingType_success() {
        PackagingType updated = PackagingType.builder().id("1").code("BOX").description("Updated").build();
        when(packagingTypeRepository.findByCode("BOX")).thenReturn(Optional.of(packagingType));
        when(packagingTypeRepository.save(updated)).thenReturn(updated);
        PackagingType result = packagingTypeService.updatePackagingType("BOX", updated);
        assertEquals(updated, result);
        verify(packagingTypeRepository).save(updated);
    }

    @Test
    void updatePackagingType_notFound() {
        PackagingType updated = PackagingType.builder().id("1").code("BOX").description("Updated").build();
        when(packagingTypeRepository.findByCode("BOX")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> packagingTypeService.updatePackagingType("BOX", updated));
        verify(packagingTypeRepository, never()).save(any());
    }

    @Test
    void deletePackagingType_success() {
        when(packagingTypeRepository.findByCode("BOX")).thenReturn(Optional.of(packagingType));
        doNothing().when(packagingTypeRepository).deleteById("1");
        assertDoesNotThrow(() -> packagingTypeService.deletePackagingType("BOX"));
        verify(packagingTypeRepository).deleteById("1");
    }

    @Test
    void deletePackagingType_notFound() {
        when(packagingTypeRepository.findByCode("BAG")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> packagingTypeService.deletePackagingType("BAG"));
        verify(packagingTypeRepository, never()).deleteById(any());
    }
} 