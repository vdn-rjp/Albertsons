package testcase;

import com.example.mec030.model.PendingPrice;
import com.example.mec030.repository.PendingPriceRepository;
import com.example.mec030.service.PendingPriceService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PendingPriceServiceTest {
    @Mock
    private PendingPriceRepository pendingPriceRepository;

    @InjectMocks
    private PendingPriceService pendingPriceService;

    private PendingPrice pendingPrice;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        pendingPrice = PendingPrice.builder()
                .id("1")
                .cic("CIC001")
                .commonCode("1001")
                .crc("CRC01")
                .price(10.0)
                .status("PENDING")
                .build();
    }

    @Test
    void getAll() {
        when(pendingPriceRepository.findAll()).thenReturn(List.of(pendingPrice));
        List<PendingPrice> result = pendingPriceService.getAll();
        assertEquals(1, result.size());
        assertEquals(pendingPrice, result.get(0));
    }

    @Test
    void getByCic_found() {
        when(pendingPriceRepository.findByCic("CIC001")).thenReturn(List.of(pendingPrice));
        List<PendingPrice> result = pendingPriceService.getByCic("CIC001");
        assertEquals(1, result.size());
        assertEquals(pendingPrice, result.get(0));
    }

    @Test
    void getByCic_notFound() {
        when(pendingPriceRepository.findByCic("CIC002")).thenReturn(List.of());
        List<PendingPrice> result = pendingPriceService.getByCic("CIC002");
        assertTrue(result.isEmpty());
    }

    @Test
    void create() {
        when(pendingPriceRepository.save(pendingPrice)).thenReturn(pendingPrice);
        PendingPrice created = pendingPriceService.create(pendingPrice);
        assertEquals(pendingPrice, created);
        verify(pendingPriceRepository).save(pendingPrice);
    }

    @Test
    void delete() {
        doNothing().when(pendingPriceRepository).deleteById("1");
        assertDoesNotThrow(() -> pendingPriceService.delete("1"));
        verify(pendingPriceRepository).deleteById("1");
    }
} 