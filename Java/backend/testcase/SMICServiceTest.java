package testcase;

import com.example.mec030.model.SMIC;
import com.example.mec030.repository.SMICRepository;
import com.example.mec030.service.SMICService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SMICServiceTest {
    @Mock
    private SMICRepository smicRepository;

    @InjectMocks
    private SMICService smicService;

    private SMIC smic;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        smic = SMIC.builder()
                .id("1")
                .group("A1")
                .category("001")
                .clazz("CL1")
                .sclass("SC1")
                .ssclass("SSC1")
                .description("Test SMIC")
                .build();
    }

    @Test
    void createSMIC_success() {
        when(smicRepository.save(smic)).thenReturn(smic);
        SMIC created = smicService.createSMIC(smic);
        assertEquals(smic, created);
        verify(smicRepository).save(smic);
    }

    @Test
    void getSMIC_found() {
        when(smicRepository.findByGroupAndCategoryAndClazzAndSclassAndSsclass("A1", "001", "CL1", "SC1", "SSC1")).thenReturn(Optional.of(smic));
        Optional<SMIC> found = smicService.getSMIC("A1", "001", "CL1", "SC1", "SSC1");
        assertTrue(found.isPresent());
        assertEquals(smic, found.get());
    }

    @Test
    void getSMIC_notFound() {
        when(smicRepository.findByGroupAndCategoryAndClazzAndSclassAndSsclass("A1", "001", "CL1", "SC1", "SSC1")).thenReturn(Optional.empty());
        Optional<SMIC> found = smicService.getSMIC("A1", "001", "CL1", "SC1", "SSC1");
        assertFalse(found.isPresent());
    }

    @Test
    void getAllSMICs() {
        when(smicRepository.findAll()).thenReturn(List.of(smic));
        List<SMIC> smics = smicService.getAllSMICs();
        assertEquals(1, smics.size());
        assertEquals(smic, smics.get(0));
    }

    @Test
    void deleteSMIC_success() {
        doNothing().when(smicRepository).deleteById("1");
        assertDoesNotThrow(() -> smicService.deleteSMIC("1"));
        verify(smicRepository).deleteById("1");
    }
} 