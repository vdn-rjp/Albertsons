package testcase;

import com.example.mec030.model.ItemAudit;
import com.example.mec030.repository.ItemAuditRepository;
import com.example.mec030.repository.ItemRepository;
import com.example.mec030.service.ItemAuditService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ItemAuditServiceTest {
    @Mock
    private ItemAuditRepository itemAuditRepository;
    @Mock
    private ItemRepository itemRepository;
    @InjectMocks
    private ItemAuditService itemAuditService;
    private ItemAudit audit;
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        audit = ItemAudit.builder()
                .id("1")
                .cic("CIC001")
                .fieldName("desc")
                .oldValue("old")
                .newValue("new")
                .userId("user")
                .timestamp(new Date())
                .build();
    }
    @Test
    void getAllAudits() {
        when(itemAuditRepository.findAll()).thenReturn(List.of(audit));
        List<ItemAudit> result = itemAuditService.getAllAudits();
        assertEquals(1, result.size());
        assertEquals(audit, result.get(0));
    }
    @Test
    void getAuditsByCic_found() {
        when(itemAuditRepository.findByCic("CIC001")).thenReturn(List.of(audit));
        List<ItemAudit> result = itemAuditService.getAuditsByCic("CIC001");
        assertEquals(1, result.size());
        assertEquals(audit, result.get(0));
    }
    @Test
    void getAuditsByCic_notFound() {
        when(itemAuditRepository.findByCic("CIC002")).thenReturn(List.of());
        List<ItemAudit> result = itemAuditService.getAuditsByCic("CIC002");
        assertTrue(result.isEmpty());
    }
    @Test
    void getAuditById_found() {
        when(itemAuditRepository.findById("1")).thenReturn(Optional.of(audit));
        Optional<ItemAudit> result = itemAuditService.getAuditById("1");
        assertTrue(result.isPresent());
        assertEquals(audit, result.get());
    }
    @Test
    void getAuditById_notFound() {
        when(itemAuditRepository.findById("2")).thenReturn(Optional.empty());
        Optional<ItemAudit> result = itemAuditService.getAuditById("2");
        assertFalse(result.isPresent());
    }
    @Test
    void createAudit_success() {
        when(itemRepository.existsByCic(audit.getCic())).thenReturn(true);
        when(itemAuditRepository.save(audit)).thenReturn(audit);
        ItemAudit created = itemAuditService.createAudit(audit);
        assertEquals(audit, created);
        verify(itemAuditRepository).save(audit);
    }
    @Test
    void createAudit_itemNotFound() {
        when(itemRepository.existsByCic(audit.getCic())).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> itemAuditService.createAudit(audit));
        verify(itemAuditRepository, never()).save(any());
    }
    @Test
    void deleteAudit() {
        doNothing().when(itemAuditRepository).deleteById("1");
        assertDoesNotThrow(() -> itemAuditService.deleteAudit("1"));
        verify(itemAuditRepository).deleteById("1");
    }
} 