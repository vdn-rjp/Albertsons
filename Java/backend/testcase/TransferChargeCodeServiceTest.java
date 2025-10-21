package testcase;

import com.example.mec030.model.TransferChargeCode;
import com.example.mec030.repository.TransferChargeCodeRepository;
import com.example.mec030.service.TransferChargeCodeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.dao.DuplicateKeyException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TransferChargeCodeServiceTest {
    @Mock
    private TransferChargeCodeRepository transferChargeCodeRepository;

    @InjectMocks
    private TransferChargeCodeService transferChargeCodeService;

    private TransferChargeCode transferChargeCode;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        transferChargeCode = TransferChargeCode.builder()
                .id("1")
                .code("TCC01")
                .description("Transfer Charge Code")
                .build();
    }

    @Test
    void createTransferChargeCode_success() {
        when(transferChargeCodeRepository.existsByCode(transferChargeCode.getCode())).thenReturn(false);
        when(transferChargeCodeRepository.save(transferChargeCode)).thenReturn(transferChargeCode);
        TransferChargeCode created = transferChargeCodeService.createTransferChargeCode(transferChargeCode);
        assertEquals(transferChargeCode, created);
        verify(transferChargeCodeRepository).save(transferChargeCode);
    }

    @Test
    void createTransferChargeCode_duplicate() {
        when(transferChargeCodeRepository.existsByCode(transferChargeCode.getCode())).thenReturn(true);
        assertThrows(DuplicateKeyException.class, () -> transferChargeCodeService.createTransferChargeCode(transferChargeCode));
        verify(transferChargeCodeRepository, never()).save(any());
    }

    @Test
    void getTransferChargeCodeByCode_found() {
        when(transferChargeCodeRepository.findByCode("TCC01")).thenReturn(Optional.of(transferChargeCode));
        Optional<TransferChargeCode> found = transferChargeCodeService.getTransferChargeCodeByCode("TCC01");
        assertTrue(found.isPresent());
        assertEquals(transferChargeCode, found.get());
    }

    @Test
    void getTransferChargeCodeByCode_notFound() {
        when(transferChargeCodeRepository.findByCode("TCC02")).thenReturn(Optional.empty());
        Optional<TransferChargeCode> found = transferChargeCodeService.getTransferChargeCodeByCode("TCC02");
        assertFalse(found.isPresent());
    }

    @Test
    void updateTransferChargeCode_success() {
        TransferChargeCode updated = TransferChargeCode.builder().id("1").code("TCC01").description("Updated").build();
        when(transferChargeCodeRepository.findByCode("TCC01")).thenReturn(Optional.of(transferChargeCode));
        when(transferChargeCodeRepository.save(updated)).thenReturn(updated);
        TransferChargeCode result = transferChargeCodeService.updateTransferChargeCode("TCC01", updated);
        assertEquals(updated, result);
        verify(transferChargeCodeRepository).save(updated);
    }

    @Test
    void updateTransferChargeCode_notFound() {
        TransferChargeCode updated = TransferChargeCode.builder().id("1").code("TCC01").description("Updated").build();
        when(transferChargeCodeRepository.findByCode("TCC01")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> transferChargeCodeService.updateTransferChargeCode("TCC01", updated));
        verify(transferChargeCodeRepository, never()).save(any());
    }

    @Test
    void deleteTransferChargeCode_success() {
        when(transferChargeCodeRepository.findByCode("TCC01")).thenReturn(Optional.of(transferChargeCode));
        doNothing().when(transferChargeCodeRepository).deleteById("1");
        assertDoesNotThrow(() -> transferChargeCodeService.deleteTransferChargeCode("TCC01"));
        verify(transferChargeCodeRepository).deleteById("1");
    }

    @Test
    void deleteTransferChargeCode_notFound() {
        when(transferChargeCodeRepository.findByCode("TCC02")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> transferChargeCodeService.deleteTransferChargeCode("TCC02"));
        verify(transferChargeCodeRepository, never()).deleteById(any());
    }
} 