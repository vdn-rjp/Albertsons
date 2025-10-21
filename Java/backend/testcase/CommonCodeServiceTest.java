package testcase;

import com.example.mec030.model.CommonCode;
import com.example.mec030.repository.CommonCodeRepository;
import com.example.mec030.service.CommonCodeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.dao.DuplicateKeyException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CommonCodeServiceTest {
    @Mock
    private CommonCodeRepository commonCodeRepository;

    @InjectMocks
    private CommonCodeService commonCodeService;

    private CommonCode commonCode;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        commonCode = CommonCode.builder()
                .id("1")
                .commonCode("1001")
                .description("Test Common Code")
                .pack("12")
                .size("500ml")
                .build();
    }

    @Test
    void createCommonCode_success() {
        when(commonCodeRepository.existsByCommonCode(commonCode.getCommonCode())).thenReturn(false);
        when(commonCodeRepository.save(commonCode)).thenReturn(commonCode);
        CommonCode created = commonCodeService.createCommonCode(commonCode);
        assertEquals(commonCode, created);
        verify(commonCodeRepository).save(commonCode);
    }

    @Test
    void createCommonCode_duplicate() {
        when(commonCodeRepository.existsByCommonCode(commonCode.getCommonCode())).thenReturn(true);
        assertThrows(DuplicateKeyException.class, () -> commonCodeService.createCommonCode(commonCode));
        verify(commonCodeRepository, never()).save(any());
    }

    @Test
    void getCommonCodeByCode_found() {
        when(commonCodeRepository.findByCommonCode("1001")).thenReturn(Optional.of(commonCode));
        Optional<CommonCode> found = commonCodeService.getCommonCodeByCode("1001");
        assertTrue(found.isPresent());
        assertEquals(commonCode, found.get());
    }

    @Test
    void getCommonCodeByCode_notFound() {
        when(commonCodeRepository.findByCommonCode("1002")).thenReturn(Optional.empty());
        Optional<CommonCode> found = commonCodeService.getCommonCodeByCode("1002");
        assertFalse(found.isPresent());
    }

    @Test
    void updateCommonCode_success() {
        CommonCode updated = CommonCode.builder().id("1").commonCode("1001").description("Updated").pack("12").size("500ml").build();
        when(commonCodeRepository.findByCommonCode("1001")).thenReturn(Optional.of(commonCode));
        when(commonCodeRepository.save(updated)).thenReturn(updated);
        CommonCode result = commonCodeService.updateCommonCode("1001", updated);
        assertEquals(updated, result);
        verify(commonCodeRepository).save(updated);
    }

    @Test
    void updateCommonCode_notFound() {
        CommonCode updated = CommonCode.builder().id("1").commonCode("1001").description("Updated").pack("12").size("500ml").build();
        when(commonCodeRepository.findByCommonCode("1001")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> commonCodeService.updateCommonCode("1001", updated));
        verify(commonCodeRepository, never()).save(any());
    }

    @Test
    void deleteCommonCode_success() {
        when(commonCodeRepository.findByCommonCode("1001")).thenReturn(Optional.of(commonCode));
        doNothing().when(commonCodeRepository).deleteById("1");
        assertDoesNotThrow(() -> commonCodeService.deleteCommonCode("1001"));
        verify(commonCodeRepository).deleteById("1");
    }

    @Test
    void deleteCommonCode_notFound() {
        when(commonCodeRepository.findByCommonCode("1002")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> commonCodeService.deleteCommonCode("1002"));
        verify(commonCodeRepository, never()).deleteById(any());
    }
} 