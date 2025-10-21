package testcase;

import com.example.mec030.model.EthnicType;
import com.example.mec030.repository.EthnicTypeRepository;
import com.example.mec030.service.EthnicTypeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.dao.DuplicateKeyException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EthnicTypeServiceTest {
    @Mock
    private EthnicTypeRepository ethnicTypeRepository;

    @InjectMocks
    private EthnicTypeService ethnicTypeService;

    private EthnicType ethnicType;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        ethnicType = EthnicType.builder()
                .id("1")
                .code("ETH01")
                .description("Ethnic Type")
                .build();
    }

    @Test
    void createEthnicType_success() {
        when(ethnicTypeRepository.existsByCode(ethnicType.getCode())).thenReturn(false);
        when(ethnicTypeRepository.save(ethnicType)).thenReturn(ethnicType);
        EthnicType created = ethnicTypeService.createEthnicType(ethnicType);
        assertEquals(ethnicType, created);
        verify(ethnicTypeRepository).save(ethnicType);
    }

    @Test
    void createEthnicType_duplicate() {
        when(ethnicTypeRepository.existsByCode(ethnicType.getCode())).thenReturn(true);
        assertThrows(DuplicateKeyException.class, () -> ethnicTypeService.createEthnicType(ethnicType));
        verify(ethnicTypeRepository, never()).save(any());
    }

    @Test
    void getEthnicTypeByCode_found() {
        when(ethnicTypeRepository.findByCode("ETH01")).thenReturn(Optional.of(ethnicType));
        Optional<EthnicType> found = ethnicTypeService.getEthnicTypeByCode("ETH01");
        assertTrue(found.isPresent());
        assertEquals(ethnicType, found.get());
    }

    @Test
    void getEthnicTypeByCode_notFound() {
        when(ethnicTypeRepository.findByCode("ETH02")).thenReturn(Optional.empty());
        Optional<EthnicType> found = ethnicTypeService.getEthnicTypeByCode("ETH02");
        assertFalse(found.isPresent());
    }

    @Test
    void updateEthnicType_success() {
        EthnicType updated = EthnicType.builder().id("1").code("ETH01").description("Updated").build();
        when(ethnicTypeRepository.findByCode("ETH01")).thenReturn(Optional.of(ethnicType));
        when(ethnicTypeRepository.save(updated)).thenReturn(updated);
        EthnicType result = ethnicTypeService.updateEthnicType("ETH01", updated);
        assertEquals(updated, result);
        verify(ethnicTypeRepository).save(updated);
    }

    @Test
    void updateEthnicType_notFound() {
        EthnicType updated = EthnicType.builder().id("1").code("ETH01").description("Updated").build();
        when(ethnicTypeRepository.findByCode("ETH01")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> ethnicTypeService.updateEthnicType("ETH01", updated));
        verify(ethnicTypeRepository, never()).save(any());
    }

    @Test
    void deleteEthnicType_success() {
        when(ethnicTypeRepository.findByCode("ETH01")).thenReturn(Optional.of(ethnicType));
        doNothing().when(ethnicTypeRepository).deleteById("1");
        assertDoesNotThrow(() -> ethnicTypeService.deleteEthnicType("ETH01"));
        verify(ethnicTypeRepository).deleteById("1");
    }

    @Test
    void deleteEthnicType_notFound() {
        when(ethnicTypeRepository.findByCode("ETH02")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> ethnicTypeService.deleteEthnicType("ETH02"));
        verify(ethnicTypeRepository, never()).deleteById(any());
    }
} 