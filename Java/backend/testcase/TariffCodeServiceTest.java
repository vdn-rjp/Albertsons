package testcase;

import com.example.mec030.model.TariffCode;
import com.example.mec030.repository.TariffCodeRepository;
import com.example.mec030.service.TariffCodeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.dao.DuplicateKeyException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TariffCodeServiceTest {
    @Mock
    private TariffCodeRepository tariffCodeRepository;

    @InjectMocks
    private TariffCodeService tariffCodeService;

    private TariffCode tariffCode;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        tariffCode = TariffCode.builder()
                .id("1")
                .code("TAR01")
                .description("Test Tariff")
                .build();
    }

    @Test
    void createTariffCode_success() {
        when(tariffCodeRepository.existsByCode(tariffCode.getCode())).thenReturn(false);
        when(tariffCodeRepository.save(tariffCode)).thenReturn(tariffCode);
        TariffCode created = tariffCodeService.createTariffCode(tariffCode);
        assertEquals(tariffCode, created);
        verify(tariffCodeRepository).save(tariffCode);
    }

    @Test
    void createTariffCode_duplicate() {
        when(tariffCodeRepository.existsByCode(tariffCode.getCode())).thenReturn(true);
        assertThrows(DuplicateKeyException.class, () -> tariffCodeService.createTariffCode(tariffCode));
        verify(tariffCodeRepository, never()).save(any());
    }

    @Test
    void getTariffCodeByCode_found() {
        when(tariffCodeRepository.findByCode("TAR01")).thenReturn(Optional.of(tariffCode));
        Optional<TariffCode> found = tariffCodeService.getTariffCodeByCode("TAR01");
        assertTrue(found.isPresent());
        assertEquals(tariffCode, found.get());
    }

    @Test
    void getTariffCodeByCode_notFound() {
        when(tariffCodeRepository.findByCode("TAR02")).thenReturn(Optional.empty());
        Optional<TariffCode> found = tariffCodeService.getTariffCodeByCode("TAR02");
        assertFalse(found.isPresent());
    }

    @Test
    void updateTariffCode_success() {
        TariffCode updated = TariffCode.builder().id("1").code("TAR01").description("Updated").build();
        when(tariffCodeRepository.findByCode("TAR01")).thenReturn(Optional.of(tariffCode));
        when(tariffCodeRepository.save(updated)).thenReturn(updated);
        TariffCode result = tariffCodeService.updateTariffCode("TAR01", updated);
        assertEquals(updated, result);
        verify(tariffCodeRepository).save(updated);
    }

    @Test
    void updateTariffCode_notFound() {
        TariffCode updated = TariffCode.builder().id("1").code("TAR01").description("Updated").build();
        when(tariffCodeRepository.findByCode("TAR01")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> tariffCodeService.updateTariffCode("TAR01", updated));
        verify(tariffCodeRepository, never()).save(any());
    }

    @Test
    void deleteTariffCode_success() {
        when(tariffCodeRepository.findByCode("TAR01")).thenReturn(Optional.of(tariffCode));
        doNothing().when(tariffCodeRepository).deleteById("1");
        assertDoesNotThrow(() -> tariffCodeService.deleteTariffCode("TAR01"));
        verify(tariffCodeRepository).deleteById("1");
    }

    @Test
    void deleteTariffCode_notFound() {
        when(tariffCodeRepository.findByCode("TAR02")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> tariffCodeService.deleteTariffCode("TAR02"));
        verify(tariffCodeRepository, never()).deleteById(any());
    }
} 