package testcase;

import com.example.mec030.model.ItemPrice;
import com.example.mec030.repository.ItemPriceRepository;
import com.example.mec030.repository.ItemRepository;
import com.example.mec030.service.ItemPriceService;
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

class ItemPriceServiceTest {
    @Mock
    private ItemPriceRepository itemPriceRepository;
    @Mock
    private ItemRepository itemRepository;
    @InjectMocks
    private ItemPriceService itemPriceService;
    private ItemPrice price;
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        price = ItemPrice.builder()
                .id("1")
                .cic("CIC001")
                .price(10.0)
                .effectiveDate(new Date())
                .status("V")
                .build();
    }
    @Test
    void getAllPrices() {
        when(itemPriceRepository.findAll()).thenReturn(List.of(price));
        List<ItemPrice> result = itemPriceService.getAllPrices();
        assertEquals(1, result.size());
        assertEquals(price, result.get(0));
    }
    @Test
    void getPricesByCic_found() {
        when(itemPriceRepository.findByCic("CIC001")).thenReturn(List.of(price));
        List<ItemPrice> result = itemPriceService.getPricesByCic("CIC001");
        assertEquals(1, result.size());
        assertEquals(price, result.get(0));
    }
    @Test
    void getPricesByCic_notFound() {
        when(itemPriceRepository.findByCic("CIC002")).thenReturn(List.of());
        List<ItemPrice> result = itemPriceService.getPricesByCic("CIC002");
        assertTrue(result.isEmpty());
    }
    @Test
    void getPriceById_found() {
        when(itemPriceRepository.findById("1")).thenReturn(Optional.of(price));
        Optional<ItemPrice> result = itemPriceService.getPriceById("1");
        assertTrue(result.isPresent());
        assertEquals(price, result.get());
    }
    @Test
    void getPriceById_notFound() {
        when(itemPriceRepository.findById("2")).thenReturn(Optional.empty());
        Optional<ItemPrice> result = itemPriceService.getPriceById("2");
        assertFalse(result.isPresent());
    }
    @Test
    void createPrice_success() {
        when(itemRepository.existsByCic(price.getCic())).thenReturn(true);
        when(itemPriceRepository.save(price)).thenReturn(price);
        ItemPrice created = itemPriceService.createPrice(price);
        assertEquals(price, created);
        verify(itemPriceRepository).save(price);
    }
    @Test
    void createPrice_itemNotFound() {
        when(itemRepository.existsByCic(price.getCic())).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> itemPriceService.createPrice(price));
        verify(itemPriceRepository, never()).save(any());
    }
    @Test
    void updatePrice_success() {
        when(itemPriceRepository.findById("1")).thenReturn(Optional.of(price));
        when(itemRepository.existsByCic(price.getCic())).thenReturn(true);
        when(itemPriceRepository.save(price)).thenReturn(price);
        ItemPrice updated = itemPriceService.updatePrice("1", price);
        assertEquals(price, updated);
        verify(itemPriceRepository).save(price);
    }
    @Test
    void updatePrice_itemNotFound() {
        when(itemPriceRepository.findById("1")).thenReturn(Optional.of(price));
        when(itemRepository.existsByCic(price.getCic())).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> itemPriceService.updatePrice("1", price));
        verify(itemPriceRepository, never()).save(any());
    }
    @Test
    void updatePrice_priceNotFound() {
        when(itemPriceRepository.findById("1")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> itemPriceService.updatePrice("1", price));
        verify(itemPriceRepository, never()).save(any());
    }
    @Test
    void deletePrice() {
        doNothing().when(itemPriceRepository).deleteById("1");
        assertDoesNotThrow(() -> itemPriceService.deletePrice("1"));
        verify(itemPriceRepository).deleteById("1");
    }
} 