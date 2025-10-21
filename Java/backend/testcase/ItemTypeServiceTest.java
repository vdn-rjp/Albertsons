package testcase;

import com.example.mec030.model.ItemType;
import com.example.mec030.repository.ItemTypeRepository;
import com.example.mec030.service.ItemTypeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.dao.DuplicateKeyException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ItemTypeServiceTest {
    @Mock
    private ItemTypeRepository itemTypeRepository;

    @InjectMocks
    private ItemTypeService itemTypeService;

    private ItemType itemType;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        itemType = ItemType.builder()
                .id("1")
                .itemType("001")
                .description("Test Item Type")
                .build();
    }

    @Test
    void createItemType_success() {
        when(itemTypeRepository.existsByItemType(itemType.getItemType())).thenReturn(false);
        when(itemTypeRepository.save(itemType)).thenReturn(itemType);
        ItemType created = itemTypeService.createItemType(itemType);
        assertEquals(itemType, created);
        verify(itemTypeRepository).save(itemType);
    }

    @Test
    void createItemType_duplicate() {
        when(itemTypeRepository.existsByItemType(itemType.getItemType())).thenReturn(true);
        assertThrows(DuplicateKeyException.class, () -> itemTypeService.createItemType(itemType));
        verify(itemTypeRepository, never()).save(any());
    }

    @Test
    void getItemTypeByCode_found() {
        when(itemTypeRepository.findByItemType("001")).thenReturn(Optional.of(itemType));
        Optional<ItemType> found = itemTypeService.getItemTypeByCode("001");
        assertTrue(found.isPresent());
        assertEquals(itemType, found.get());
    }

    @Test
    void getItemTypeByCode_notFound() {
        when(itemTypeRepository.findByItemType("002")).thenReturn(Optional.empty());
        Optional<ItemType> found = itemTypeService.getItemTypeByCode("002");
        assertFalse(found.isPresent());
    }

    @Test
    void updateItemType_success() {
        ItemType updated = ItemType.builder().id("1").itemType("001").description("Updated").build();
        when(itemTypeRepository.findByItemType("001")).thenReturn(Optional.of(itemType));
        when(itemTypeRepository.save(updated)).thenReturn(updated);
        ItemType result = itemTypeService.updateItemType("001", updated);
        assertEquals(updated, result);
        verify(itemTypeRepository).save(updated);
    }

    @Test
    void updateItemType_notFound() {
        ItemType updated = ItemType.builder().id("1").itemType("001").description("Updated").build();
        when(itemTypeRepository.findByItemType("001")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> itemTypeService.updateItemType("001", updated));
        verify(itemTypeRepository, never()).save(any());
    }

    @Test
    void deleteItemType_success() {
        when(itemTypeRepository.findByItemType("001")).thenReturn(Optional.of(itemType));
        doNothing().when(itemTypeRepository).deleteById("1");
        assertDoesNotThrow(() -> itemTypeService.deleteItemType("001"));
        verify(itemTypeRepository).deleteById("1");
    }

    @Test
    void deleteItemType_notFound() {
        when(itemTypeRepository.findByItemType("002")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> itemTypeService.deleteItemType("002"));
        verify(itemTypeRepository, never()).deleteById(any());
    }
} 