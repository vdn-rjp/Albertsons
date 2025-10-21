package testcase;

import com.example.mec030.model.SCOPChange;
import com.example.mec030.repository.SCOPChangeRepository;
import com.example.mec030.service.SCOPChangeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SCOPChangeServiceTest {
    @Mock
    private SCOPChangeRepository scopChangeRepository;

    @InjectMocks
    private SCOPChangeService scopChangeService;

    private SCOPChange scopChange;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        scopChange = SCOPChange.builder()
                .id("1")
                .cic("CIC001")
                .changeType("CODE_CHANGE")
                .oldValue("OLD")
                .newValue("NEW")
                .build();
    }

    @Test
    void getAll() {
        when(scopChangeRepository.findAll()).thenReturn(List.of(scopChange));
        List<SCOPChange> result = scopChangeService.getAll();
        assertEquals(1, result.size());
        assertEquals(scopChange, result.get(0));
    }

    @Test
    void getByCic_found() {
        when(scopChangeRepository.findByCic("CIC001")).thenReturn(List.of(scopChange));
        List<SCOPChange> result = scopChangeService.getByCic("CIC001");
        assertEquals(1, result.size());
        assertEquals(scopChange, result.get(0));
    }

    @Test
    void getByCic_notFound() {
        when(scopChangeRepository.findByCic("CIC002")).thenReturn(List.of());
        List<SCOPChange> result = scopChangeService.getByCic("CIC002");
        assertTrue(result.isEmpty());
    }

    @Test
    void create() {
        when(scopChangeRepository.save(scopChange)).thenReturn(scopChange);
        SCOPChange created = scopChangeService.create(scopChange);
        assertEquals(scopChange, created);
        verify(scopChangeRepository).save(scopChange);
    }

    @Test
    void delete() {
        doNothing().when(scopChangeRepository).deleteById("1");
        assertDoesNotThrow(() -> scopChangeService.delete("1"));
        verify(scopChangeRepository).deleteById("1");
    }
} 