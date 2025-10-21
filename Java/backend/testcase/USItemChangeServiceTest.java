package testcase;

import com.example.mec030.model.USItemChange;
import com.example.mec030.repository.USItemChangeRepository;
import com.example.mec030.service.USItemChangeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class USItemChangeServiceTest {
    @Mock
    private USItemChangeRepository usItemChangeRepository;

    @InjectMocks
    private USItemChangeService usItemChangeService;

    private USItemChange usItemChange;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        usItemChange = USItemChange.builder()
                .id("1")
                .cic("CIC001")
                .changeType("SMIC")
                .status("PENDING")
                .build();
    }

    @Test
    void getAll() {
        when(usItemChangeRepository.findAll()).thenReturn(List.of(usItemChange));
        List<USItemChange> result = usItemChangeService.getAll();
        assertEquals(1, result.size());
        assertEquals(usItemChange, result.get(0));
    }

    @Test
    void getByCic_found() {
        when(usItemChangeRepository.findByCic("CIC001")).thenReturn(List.of(usItemChange));
        List<USItemChange> result = usItemChangeService.getByCic("CIC001");
        assertEquals(1, result.size());
        assertEquals(usItemChange, result.get(0));
    }

    @Test
    void getByCic_notFound() {
        when(usItemChangeRepository.findByCic("CIC002")).thenReturn(List.of());
        List<USItemChange> result = usItemChangeService.getByCic("CIC002");
        assertTrue(result.isEmpty());
    }

    @Test
    void create() {
        when(usItemChangeRepository.save(usItemChange)).thenReturn(usItemChange);
        USItemChange created = usItemChangeService.create(usItemChange);
        assertEquals(usItemChange, created);
        verify(usItemChangeRepository).save(usItemChange);
    }

    @Test
    void delete() {
        doNothing().when(usItemChangeRepository).deleteById("1");
        assertDoesNotThrow(() -> usItemChangeService.delete("1"));
        verify(usItemChangeRepository).deleteById("1");
    }
} 