package com.example.mec030.service;

import com.example.mec030.model.CRC;
import com.example.mec030.repository.CRCRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.dao.DuplicateKeyException;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Service
public class CRCService {
    private final CRCRepository crcRepository;

    @Autowired
    public CRCService(CRCRepository crcRepository) {
        this.crcRepository = crcRepository;
    }

    public List<CRC> getAllCRCs() {
        return crcRepository.findAll();
    }

    public Optional<CRC> getCRCByCode(String crc) {
        return crcRepository.findByCrc(crc);
    }

    public CRC createCRC(@Valid CRC crc) {
        if (crcRepository.existsByCrc(crc.getCrc())) {
            throw new DuplicateKeyException("CRC already exists");
        }
        return crcRepository.save(crc);
    }

    public CRC updateCRC(String crc, @Valid CRC updatedCRC) {
        CRC existing = crcRepository.findByCrc(crc)
                .orElseThrow(() -> new IllegalArgumentException("CRC not found"));
        updatedCRC.setId(existing.getId());
        return crcRepository.save(updatedCRC);
    }

    public void deleteCRC(String crc) {
        CRC existing = crcRepository.findByCrc(crc)
                .orElseThrow(() -> new IllegalArgumentException("CRC not found"));
        crcRepository.deleteById(existing.getId());
    }
} 