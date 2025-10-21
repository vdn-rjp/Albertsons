package testcase;

import com.example.mec030.model.COOL;
import com.example.mec030.repository.COOLRepository;
import com.example.mec030.service.COOLService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.dao.DuplicateKeyException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class COOLServiceTest {
    @Mock
    private COOLRepository coolRepository;

    @InjectMocks
    private COOLService coolService;

    private COOL cool;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        cool = COOL.builder()
                .id("1")
                .code("US")
                .description("United States")
                .build();
    }

    @Test
    void createCOOL_success() {
        when(coolRepository.existsByCode(cool.getCode())).thenReturn(false);
        when(coolRepository.save(cool)).thenReturn(cool);
        COOL created = coolService.createCOOL(cool);
        assertEquals(cool, created);
        verify(coolRepository).save(cool);
    }

    @Test
    void createCOOL_duplicate() {
        when(coolRepository.existsByCode(cool.getCode())).thenReturn(true);
        assertThrows(DuplicateKeyException.class, () -> coolService.createCOOL(cool));
        verify(coolRepository, never()).save(any());
    }

    @Test
    void getCOOLByCode_found() {
        when(coolRepository.findByCode("US")).thenReturn(Optional.of(cool));
        Optional<COOL> found = coolService.getCOOLByCode("US");
        assertTrue(found.isPresent());
        assertEquals(cool, found.get());
    }

    @Test
    void getCOOLByCode_notFound() {
        when(coolRepository.findByCode("CA")).thenReturn(Optional.empty());
        Optional<COOL> found = coolService.getCOOLByCode("CA");
        assertFalse(found.isPresent());
    }

    @Test
    void updateCOOL_success() {
        COOL updated = COOL.builder().id("1").code("US").description("Updated").build();
        when(coolRepository.findByCode("US")).thenReturn(Optional.of(cool));
        when(coolRepository.save(updated)).thenReturn(updated);
        COOL result = coolService.updateCOOL("US", updated);
        assertEquals(updated, result);
        verify(coolRepository).save(updated);
    }

    @Test
    void updateCOOL_notFound() {
        COOL updated = COOL.builder().id("1").code("US").description("Updated").build();
        when(coolRepository.findByCode("US")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> coolService.updateCOOL("US", updated));
        verify(coolRepository, never()).save(any());
    }

    @Test
    void deleteCOOL_success() {
        when(coolRepository.findByCode("US")).thenReturn(Optional.of(cool));
        doNothing().when(coolRepository).deleteById("1");
        assertDoesNotThrow(() -> coolService.deleteCOOL("US"));
        verify(coolRepository).deleteById("1");
    }

    @Test
    void deleteCOOL_notFound() {
        when(coolRepository.findByCode("CA")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> coolService.deleteCOOL("CA"));
        verify(coolRepository, never()).deleteById(any());
    }
} 