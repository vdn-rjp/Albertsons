package testcase;

import com.example.mec030.model.SeasonalType;
import com.example.mec030.repository.SeasonalTypeRepository;
import com.example.mec030.service.SeasonalTypeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.dao.DuplicateKeyException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SeasonalTypeServiceTest {
    @Mock
    private SeasonalTypeRepository seasonalTypeRepository;

    @InjectMocks
    private SeasonalTypeService seasonalTypeService;

    private SeasonalType seasonalType;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        seasonalType = SeasonalType.builder()
                .id("1")
                .code("SEAS01")
                .description("Seasonal Type")
                .build();
    }

    @Test
    void createSeasonalType_success() {
        when(seasonalTypeRepository.existsByCode(seasonalType.getCode())).thenReturn(false);
        when(seasonalTypeRepository.save(seasonalType)).thenReturn(seasonalType);
        SeasonalType created = seasonalTypeService.createSeasonalType(seasonalType);
        assertEquals(seasonalType, created);
        verify(seasonalTypeRepository).save(seasonalType);
    }

    @Test
    void createSeasonalType_duplicate() {
        when(seasonalTypeRepository.existsByCode(seasonalType.getCode())).thenReturn(true);
        assertThrows(DuplicateKeyException.class, () -> seasonalTypeService.createSeasonalType(seasonalType));
        verify(seasonalTypeRepository, never()).save(any());
    }

    @Test
    void getSeasonalTypeByCode_found() {
        when(seasonalTypeRepository.findByCode("SEAS01")).thenReturn(Optional.of(seasonalType));
        Optional<SeasonalType> found = seasonalTypeService.getSeasonalTypeByCode("SEAS01");
        assertTrue(found.isPresent());
        assertEquals(seasonalType, found.get());
    }

    @Test
    void getSeasonalTypeByCode_notFound() {
        when(seasonalTypeRepository.findByCode("SEAS02")).thenReturn(Optional.empty());
        Optional<SeasonalType> found = seasonalTypeService.getSeasonalTypeByCode("SEAS02");
        assertFalse(found.isPresent());
    }

    @Test
    void updateSeasonalType_success() {
        SeasonalType updated = SeasonalType.builder().id("1").code("SEAS01").description("Updated").build();
        when(seasonalTypeRepository.findByCode("SEAS01")).thenReturn(Optional.of(seasonalType));
        when(seasonalTypeRepository.save(updated)).thenReturn(updated);
        SeasonalType result = seasonalTypeService.updateSeasonalType("SEAS01", updated);
        assertEquals(updated, result);
        verify(seasonalTypeRepository).save(updated);
    }

    @Test
    void updateSeasonalType_notFound() {
        SeasonalType updated = SeasonalType.builder().id("1").code("SEAS01").description("Updated").build();
        when(seasonalTypeRepository.findByCode("SEAS01")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> seasonalTypeService.updateSeasonalType("SEAS01", updated));
        verify(seasonalTypeRepository, never()).save(any());
    }

    @Test
    void deleteSeasonalType_success() {
        when(seasonalTypeRepository.findByCode("SEAS01")).thenReturn(Optional.of(seasonalType));
        doNothing().when(seasonalTypeRepository).deleteById("1");
        assertDoesNotThrow(() -> seasonalTypeService.deleteSeasonalType("SEAS01"));
        verify(seasonalTypeRepository).deleteById("1");
    }

    @Test
    void deleteSeasonalType_notFound() {
        when(seasonalTypeRepository.findByCode("SEAS02")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> seasonalTypeService.deleteSeasonalType("SEAS02"));
        verify(seasonalTypeRepository, never()).deleteById(any());
    }
} 