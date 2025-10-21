package testcase;

import com.example.mec030.model.ItemWarehouse;
import com.example.mec030.repository.ItemWarehouseRepository;
import com.example.mec030.repository.ItemRepository;
import com.example.mec030.service.ItemWarehouseService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ItemWarehouseServiceTest {
    @Mock
    private ItemWarehouseRepository itemWarehouseRepository;
    @Mock
    private ItemRepository itemRepository;
    @InjectMocks
    private ItemWarehouseService itemWarehouseService;
    private ItemWarehouse warehouse;
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        warehouse = ItemWarehouse.builder()
                .id("1")
                .cic("CIC001")
                .warehouseCode("WH01")
                .quantity(10)
                .status("V")
                .build();
    }
    @Test
    void getAllWarehouses() {
        when(itemWarehouseRepository.findAll()).thenReturn(List.of(warehouse));
        List<ItemWarehouse> result = itemWarehouseService.getAllWarehouses();
        assertEquals(1, result.size());
        assertEquals(warehouse, result.get(0));
    }
    @Test
    void getWarehousesByCic_found() {
        when(itemWarehouseRepository.findByCic("CIC001")).thenReturn(List.of(warehouse));
        List<ItemWarehouse> result = itemWarehouseService.getWarehousesByCic("CIC001");
        assertEquals(1, result.size());
        assertEquals(warehouse, result.get(0));
    }
    @Test
    void getWarehousesByCic_notFound() {
        when(itemWarehouseRepository.findByCic("CIC002")).thenReturn(List.of());
        List<ItemWarehouse> result = itemWarehouseService.getWarehousesByCic("CIC002");
        assertTrue(result.isEmpty());
    }
    @Test
    void getWarehouseById_found() {
        when(itemWarehouseRepository.findById("1")).thenReturn(Optional.of(warehouse));
        Optional<ItemWarehouse> result = itemWarehouseService.getWarehouseById("1");
        assertTrue(result.isPresent());
        assertEquals(warehouse, result.get());
    }
    @Test
    void getWarehouseById_notFound() {
        when(itemWarehouseRepository.findById("2")).thenReturn(Optional.empty());
        Optional<ItemWarehouse> result = itemWarehouseService.getWarehouseById("2");
        assertFalse(result.isPresent());
    }
    @Test
    void createWarehouse_success() {
        when(itemRepository.existsByCic(warehouse.getCic())).thenReturn(true);
        when(itemWarehouseRepository.save(warehouse)).thenReturn(warehouse);
        ItemWarehouse created = itemWarehouseService.createWarehouse(warehouse);
        assertEquals(warehouse, created);
        verify(itemWarehouseRepository).save(warehouse);
    }
    @Test
    void createWarehouse_itemNotFound() {
        when(itemRepository.existsByCic(warehouse.getCic())).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> itemWarehouseService.createWarehouse(warehouse));
        verify(itemWarehouseRepository, never()).save(any());
    }
    @Test
    void updateWarehouse_success() {
        when(itemWarehouseRepository.findById("1")).thenReturn(Optional.of(warehouse));
        when(itemRepository.existsByCic(warehouse.getCic())).thenReturn(true);
        when(itemWarehouseRepository.save(warehouse)).thenReturn(warehouse);
        ItemWarehouse updated = itemWarehouseService.updateWarehouse("1", warehouse);
        assertEquals(warehouse, updated);
        verify(itemWarehouseRepository).save(warehouse);
    }
    @Test
    void updateWarehouse_itemNotFound() {
        when(itemWarehouseRepository.findById("1")).thenReturn(Optional.of(warehouse));
        when(itemRepository.existsByCic(warehouse.getCic())).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> itemWarehouseService.updateWarehouse("1", warehouse));
        verify(itemWarehouseRepository, never()).save(any());
    }
    @Test
    void updateWarehouse_warehouseNotFound() {
        when(itemWarehouseRepository.findById("1")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> itemWarehouseService.updateWarehouse("1", warehouse));
        verify(itemWarehouseRepository, never()).save(any());
    }
    @Test
    void deleteWarehouse() {
        doNothing().when(itemWarehouseRepository).deleteById("1");
        assertDoesNotThrow(() -> itemWarehouseService.deleteWarehouse("1"));
        verify(itemWarehouseRepository).deleteById("1");
    }
} 