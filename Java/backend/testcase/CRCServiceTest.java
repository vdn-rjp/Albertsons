package testcase;

import com.example.mec030.model.CRC;
import com.example.mec030.repository.CRCRepository;
import com.example.mec030.service.CRCService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.dao.DuplicateKeyException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CRCServiceTest {
    @Mock
    private CRCRepository crcRepository;

    @InjectMocks
    private CRCService crcService;

    private CRC crc;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        crc = CRC.builder()
                .id("1")
                .crc("CRC01")
                .description("Test CRC")
                .build();
    }

    @Test
    void createCRC_success() {
        when(crcRepository.existsByCrc(crc.getCrc())).thenReturn(false);
        when(crcRepository.save(crc)).thenReturn(crc);
        CRC created = crcService.createCRC(crc);
        assertEquals(crc, created);
        verify(crcRepository).save(crc);
    }

    @Test
    void createCRC_duplicate() {
        when(crcRepository.existsByCrc(crc.getCrc())).thenReturn(true);
        assertThrows(DuplicateKeyException.class, () -> crcService.createCRC(crc));
        verify(crcRepository, never()).save(any());
    }

    @Test
    void getCRCByCode_found() {
        when(crcRepository.findByCrc("CRC01")).thenReturn(Optional.of(crc));
        Optional<CRC> found = crcService.getCRCByCode("CRC01");
        assertTrue(found.isPresent());
        assertEquals(crc, found.get());
    }

    @Test
    void getCRCByCode_notFound() {
        when(crcRepository.findByCrc("CRC02")).thenReturn(Optional.empty());
        Optional<CRC> found = crcService.getCRCByCode("CRC02");
        assertFalse(found.isPresent());
    }

    @Test
    void updateCRC_success() {
        CRC updated = CRC.builder().id("1").crc("CRC01").description("Updated").build();
        when(crcRepository.findByCrc("CRC01")).thenReturn(Optional.of(crc));
        when(crcRepository.save(updated)).thenReturn(updated);
        CRC result = crcService.updateCRC("CRC01", updated);
        assertEquals(updated, result);
        verify(crcRepository).save(updated);
    }

    @Test
    void updateCRC_notFound() {
        CRC updated = CRC.builder().id("1").crc("CRC01").description("Updated").build();
        when(crcRepository.findByCrc("CRC01")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> crcService.updateCRC("CRC01", updated));
        verify(crcRepository, never()).save(any());
    }

    @Test
    void deleteCRC_success() {
        when(crcRepository.findByCrc("CRC01")).thenReturn(Optional.of(crc));
        doNothing().when(crcRepository).deleteById("1");
        assertDoesNotThrow(() -> crcService.deleteCRC("CRC01"));
        verify(crcRepository).deleteById("1");
    }

    @Test
    void deleteCRC_notFound() {
        when(crcRepository.findByCrc("CRC02")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> crcService.deleteCRC("CRC02"));
        verify(crcRepository, never()).deleteById(any());
    }
} 