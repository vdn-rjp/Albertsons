package testcase;

import com.example.mec030.model.ItemROG;
import com.example.mec030.repository.ItemROGRepository;
import com.example.mec030.repository.ItemRepository;
import com.example.mec030.service.ItemROGService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ItemROGServiceTest {
    @Mock
    private ItemROGRepository itemROGRepository;
    @Mock
    private ItemRepository itemRepository;
    @InjectMocks
    private ItemROGService itemROGService;
    private ItemROG rog;
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        rog = ItemROG.builder()
                .id("1")
                .cic("CIC001")
                .rogCode("ROG01")
                .status("V")
                .description("Test ROG")
                .build();
    }
    @Test
    void getAllROGs() {
        when(itemROGRepository.findAll()).thenReturn(List.of(rog));
        List<ItemROG> result = itemROGService.getAllROGs();
        assertEquals(1, result.size());
        assertEquals(rog, result.get(0));
    }
    @Test
    void getROGsByCic_found() {
        when(itemROGRepository.findByCic("CIC001")).thenReturn(List.of(rog));
        List<ItemROG> result = itemROGService.getROGsByCic("CIC001");
        assertEquals(1, result.size());
        assertEquals(rog, result.get(0));
    }
    @Test
    void getROGsByCic_notFound() {
        when(itemROGRepository.findByCic("CIC002")).thenReturn(List.of());
        List<ItemROG> result = itemROGService.getROGsByCic("CIC002");
        assertTrue(result.isEmpty());
    }
    @Test
    void getROGById_found() {
        when(itemROGRepository.findById("1")).thenReturn(Optional.of(rog));
        Optional<ItemROG> result = itemROGService.getROGById("1");
        assertTrue(result.isPresent());
        assertEquals(rog, result.get());
    }
    @Test
    void getROGById_notFound() {
        when(itemROGRepository.findById("2")).thenReturn(Optional.empty());
        Optional<ItemROG> result = itemROGService.getROGById("2");
        assertFalse(result.isPresent());
    }
    @Test
    void createROG_success() {
        when(itemRepository.existsByCic(rog.getCic())).thenReturn(true);
        when(itemROGRepository.save(rog)).thenReturn(rog);
        ItemROG created = itemROGService.createROG(rog);
        assertEquals(rog, created);
        verify(itemROGRepository).save(rog);
    }
    @Test
    void createROG_itemNotFound() {
        when(itemRepository.existsByCic(rog.getCic())).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> itemROGService.createROG(rog));
        verify(itemROGRepository, never()).save(any());
    }
    @Test
    void updateROG_success() {
        when(itemROGRepository.findById("1")).thenReturn(Optional.of(rog));
        when(itemRepository.existsByCic(rog.getCic())).thenReturn(true);
        when(itemROGRepository.save(rog)).thenReturn(rog);
        ItemROG updated = itemROGService.updateROG("1", rog);
        assertEquals(rog, updated);
        verify(itemROGRepository).save(rog);
    }
    @Test
    void updateROG_itemNotFound() {
        when(itemROGRepository.findById("1")).thenReturn(Optional.of(rog));
        when(itemRepository.existsByCic(rog.getCic())).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> itemROGService.updateROG("1", rog));
        verify(itemROGRepository, never()).save(any());
    }
    @Test
    void updateROG_rogNotFound() {
        when(itemROGRepository.findById("1")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> itemROGService.updateROG("1", rog));
        verify(itemROGRepository, never()).save(any());
    }
    @Test
    void deleteROG() {
        doNothing().when(itemROGRepository).deleteById("1");
        assertDoesNotThrow(() -> itemROGService.deleteROG("1"));
        verify(itemROGRepository).deleteById("1");
    }
} 