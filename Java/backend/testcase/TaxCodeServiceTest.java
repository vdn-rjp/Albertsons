package testcase;

import com.example.mec030.model.TaxCode;
import com.example.mec030.repository.TaxCodeRepository;
import com.example.mec030.service.TaxCodeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.dao.DuplicateKeyException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TaxCodeServiceTest {
    @Mock
    private TaxCodeRepository taxCodeRepository;

    @InjectMocks
    private TaxCodeService taxCodeService;

    private TaxCode taxCode;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        taxCode = TaxCode.builder()
                .id("1")
                .code("GST")
                .description("Goods and Services Tax")
                .type("Federal")
                .build();
    }

    @Test
    void createTaxCode_success() {
        when(taxCodeRepository.existsByCode(taxCode.getCode())).thenReturn(false);
        when(taxCodeRepository.save(taxCode)).thenReturn(taxCode);
        TaxCode created = taxCodeService.createTaxCode(taxCode);
        assertEquals(taxCode, created);
        verify(taxCodeRepository).save(taxCode);
    }

    @Test
    void createTaxCode_duplicate() {
        when(taxCodeRepository.existsByCode(taxCode.getCode())).thenReturn(true);
        assertThrows(DuplicateKeyException.class, () -> taxCodeService.createTaxCode(taxCode));
        verify(taxCodeRepository, never()).save(any());
    }

    @Test
    void getTaxCodeByCode_found() {
        when(taxCodeRepository.findByCode("GST")).thenReturn(Optional.of(taxCode));
        Optional<TaxCode> found = taxCodeService.getTaxCodeByCode("GST");
        assertTrue(found.isPresent());
        assertEquals(taxCode, found.get());
    }

    @Test
    void getTaxCodeByCode_notFound() {
        when(taxCodeRepository.findByCode("PST")).thenReturn(Optional.empty());
        Optional<TaxCode> found = taxCodeService.getTaxCodeByCode("PST");
        assertFalse(found.isPresent());
    }

    @Test
    void updateTaxCode_success() {
        TaxCode updated = TaxCode.builder().id("1").code("GST").description("Updated").type("Federal").build();
        when(taxCodeRepository.findByCode("GST")).thenReturn(Optional.of(taxCode));
        when(taxCodeRepository.save(updated)).thenReturn(updated);
        TaxCode result = taxCodeService.updateTaxCode("GST", updated);
        assertEquals(updated, result);
        verify(taxCodeRepository).save(updated);
    }

    @Test
    void updateTaxCode_notFound() {
        TaxCode updated = TaxCode.builder().id("1").code("GST").description("Updated").type("Federal").build();
        when(taxCodeRepository.findByCode("GST")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> taxCodeService.updateTaxCode("GST", updated));
        verify(taxCodeRepository, never()).save(any());
    }

    @Test
    void deleteTaxCode_success() {
        when(taxCodeRepository.findByCode("GST")).thenReturn(Optional.of(taxCode));
        doNothing().when(taxCodeRepository).deleteById("1");
        assertDoesNotThrow(() -> taxCodeService.deleteTaxCode("GST"));
        verify(taxCodeRepository).deleteById("1");
    }

    @Test
    void deleteTaxCode_notFound() {
        when(taxCodeRepository.findByCode("PST")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> taxCodeService.deleteTaxCode("PST"));
        verify(taxCodeRepository, never()).deleteById(any());
    }
} 