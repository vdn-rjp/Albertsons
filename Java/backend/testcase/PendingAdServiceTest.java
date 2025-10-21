package testcase;

import com.example.mec030.model.PendingAd;
import com.example.mec030.repository.PendingAdRepository;
import com.example.mec030.service.PendingAdService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PendingAdServiceTest {
    @Mock
    private PendingAdRepository pendingAdRepository;

    @InjectMocks
    private PendingAdService pendingAdService;

    private PendingAd pendingAd;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        pendingAd = PendingAd.builder()
                .id("1")
                .cic("CIC001")
                .commonCode("1001")
                .crc("CRC01")
                .status("PENDING")
                .build();
    }

    @Test
    void getAll() {
        when(pendingAdRepository.findAll()).thenReturn(List.of(pendingAd));
        List<PendingAd> result = pendingAdService.getAll();
        assertEquals(1, result.size());
        assertEquals(pendingAd, result.get(0));
    }

    @Test
    void getByCic_found() {
        when(pendingAdRepository.findByCic("CIC001")).thenReturn(List.of(pendingAd));
        List<PendingAd> result = pendingAdService.getByCic("CIC001");
        assertEquals(1, result.size());
        assertEquals(pendingAd, result.get(0));
    }

    @Test
    void getByCic_notFound() {
        when(pendingAdRepository.findByCic("CIC002")).thenReturn(List.of());
        List<PendingAd> result = pendingAdService.getByCic("CIC002");
        assertTrue(result.isEmpty());
    }

    @Test
    void create() {
        when(pendingAdRepository.save(pendingAd)).thenReturn(pendingAd);
        PendingAd created = pendingAdService.create(pendingAd);
        assertEquals(pendingAd, created);
        verify(pendingAdRepository).save(pendingAd);
    }

    @Test
    void delete() {
        doNothing().when(pendingAdRepository).deleteById("1");
        assertDoesNotThrow(() -> pendingAdService.delete("1"));
        verify(pendingAdRepository).deleteById("1");
    }
} 