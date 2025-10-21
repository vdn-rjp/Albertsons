package testcase;

import com.example.mec030.model.ItemUPC;
import com.example.mec030.model.Item;
import com.example.mec030.repository.ItemUPCRepository;
import com.example.mec030.repository.ItemRepository;
import com.example.mec030.service.ItemUPCService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ItemUPCServiceTest {
    @Mock
    private ItemUPCRepository itemUPCRepository;
    @Mock
    private ItemRepository itemRepository;
    @InjectMocks
    private ItemUPCService itemUPCService;
    private ItemUPC upc;
    private Item item;
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        upc = ItemUPC.builder()
                .id("1")
                .cic("CIC001")
                .upc("123456789012")
                .status("V")
                .description("Test UPC")
                .type("PRIMARY")
                .build();
        item = Item.builder()
                .cic("CIC001")
                .displayItem(true)
                .build();
    }
    @Test
    void getAllUPCs() {
        when(itemUPCRepository.findAll()).thenReturn(List.of(upc));
        List<ItemUPC> result = itemUPCService.getAllUPCs();
        assertEquals(1, result.size());
        assertEquals(upc, result.get(0));
    }
    @Test
    void getUPCsByCic_found() {
        when(itemUPCRepository.findByCic("CIC001")).thenReturn(List.of(upc));
        List<ItemUPC> result = itemUPCService.getUPCsByCic("CIC001");
        assertEquals(1, result.size());
        assertEquals(upc, result.get(0));
    }
    @Test
    void getUPCsByCic_notFound() {
        when(itemUPCRepository.findByCic("CIC002")).thenReturn(List.of());
        List<ItemUPC> result = itemUPCService.getUPCsByCic("CIC002");
        assertTrue(result.isEmpty());
    }
    @Test
    void getUPCsByUpc_found() {
        when(itemUPCRepository.findByUpc("123456789012")).thenReturn(List.of(upc));
        List<ItemUPC> result = itemUPCService.getUPCsByUpc("123456789012");
        assertEquals(1, result.size());
        assertEquals(upc, result.get(0));
    }
    @Test
    void getUPCsByUpc_notFound() {
        when(itemUPCRepository.findByUpc("000000000000")).thenReturn(List.of());
        List<ItemUPC> result = itemUPCService.getUPCsByUpc("000000000000");
        assertTrue(result.isEmpty());
    }
    @Test
    void getUPCById_found() {
        when(itemUPCRepository.findById("1")).thenReturn(Optional.of(upc));
        Optional<ItemUPC> result = itemUPCService.getUPCById("1");
        assertTrue(result.isPresent());
        assertEquals(upc, result.get());
    }
    @Test
    void getUPCById_notFound() {
        when(itemUPCRepository.findById("2")).thenReturn(Optional.empty());
        Optional<ItemUPC> result = itemUPCService.getUPCById("2");
        assertFalse(result.isPresent());
    }
    @Test
    void createUPC_success() {
        when(itemRepository.existsByCic(upc.getCic())).thenReturn(true);
        when(itemUPCRepository.save(upc)).thenReturn(upc);
        ItemUPC created = itemUPCService.createUPC(upc);
        assertEquals(upc, created);
        verify(itemUPCRepository).save(upc);
    }
    @Test
    void createUPC_itemNotFound() {
        when(itemRepository.existsByCic(upc.getCic())).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> itemUPCService.createUPC(upc));
        verify(itemUPCRepository, never()).save(any());
    }
    @Test
    void updateUPC_success() {
        when(itemUPCRepository.findById("1")).thenReturn(Optional.of(upc));
        when(itemRepository.existsByCic(upc.getCic())).thenReturn(true);
        when(itemUPCRepository.save(upc)).thenReturn(upc);
        ItemUPC updated = itemUPCService.updateUPC("1", upc);
        assertEquals(upc, updated);
        verify(itemUPCRepository).save(upc);
    }
    @Test
    void updateUPC_itemNotFound() {
        when(itemUPCRepository.findById("1")).thenReturn(Optional.of(upc));
        when(itemRepository.existsByCic(upc.getCic())).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> itemUPCService.updateUPC("1", upc));
        verify(itemUPCRepository, never()).save(any());
    }
    @Test
    void updateUPC_upcNotFound() {
        when(itemUPCRepository.findById("1")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> itemUPCService.updateUPC("1", upc));
        verify(itemUPCRepository, never()).save(any());
    }
    @Test
    void deleteUPC() {
        doNothing().when(itemUPCRepository).deleteById("1");
        assertDoesNotThrow(() -> itemUPCService.deleteUPC("1"));
        verify(itemUPCRepository).deleteById("1");
    }
    @Test
    void assignLacUpc_success() {
        when(itemRepository.findByCic("CIC001")).thenReturn(Optional.of(item));
        when(itemUPCRepository.findByCic("CIC001")).thenReturn(List.of(upc));
        when(itemUPCRepository.save(any())).thenAnswer(i -> i.getArgument(0));
        ItemUPC lac = itemUPCService.assignLacUpc("CIC001", "LAC123", "LAC Desc");
        assertEquals("CIC001", lac.getCic());
        assertEquals("LAC123", lac.getUpc());
        assertEquals("LAC", lac.getType());
        assertEquals("LAC Desc", lac.getDescription());
        assertEquals("V", lac.getStatus());
    }
    @Test
    void assignLacUpc_itemNotFound() {
        when(itemRepository.findByCic("CIC001")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> itemUPCService.assignLacUpc("CIC001", "LAC123", "LAC Desc"));
    }
    @Test
    void assignLacUpc_notDisplayer() {
        item.setDisplayItem(false);
        when(itemRepository.findByCic("CIC001")).thenReturn(Optional.of(item));
        assertThrows(IllegalArgumentException.class, () -> itemUPCService.assignLacUpc("CIC001", "LAC123", "LAC Desc"));
    }
    @Test
    void assignLacUpc_duplicateLac() {
        ItemUPC lacUpc = ItemUPC.builder().cic("CIC001").upc("LAC123").type("LAC").build();
        when(itemRepository.findByCic("CIC001")).thenReturn(Optional.of(item));
        when(itemUPCRepository.findByCic("CIC001")).thenReturn(List.of(lacUpc));
        assertThrows(IllegalArgumentException.class, () -> itemUPCService.assignLacUpc("CIC001", "LAC123", "LAC Desc"));
    }
} 