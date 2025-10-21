package com.example.mec030.service;

import com.example.mec030.model.TransferChargeCode;
import com.example.mec030.repository.TransferChargeCodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.dao.DuplicateKeyException;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Service
public class TransferChargeCodeService {
    private final TransferChargeCodeRepository transferChargeCodeRepository;

    @Autowired
    public TransferChargeCodeService(TransferChargeCodeRepository transferChargeCodeRepository) {
        this.transferChargeCodeRepository = transferChargeCodeRepository;
    }

    public List<TransferChargeCode> getAllTransferChargeCodes() {
        return transferChargeCodeRepository.findAll();
    }

    public Optional<TransferChargeCode> getTransferChargeCodeByCode(String code) {
        return transferChargeCodeRepository.findByCode(code);
    }

    public TransferChargeCode createTransferChargeCode(@Valid TransferChargeCode code) {
        if (transferChargeCodeRepository.existsByCode(code.getCode())) {
            throw new DuplicateKeyException("Transfer charge code already exists");
        }
        return transferChargeCodeRepository.save(code);
    }

    public TransferChargeCode updateTransferChargeCode(String code, @Valid TransferChargeCode updatedCode) {
        TransferChargeCode existing = transferChargeCodeRepository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("Transfer charge code not found"));
        updatedCode.setId(existing.getId());
        return transferChargeCodeRepository.save(updatedCode);
    }

    public void deleteTransferChargeCode(String code) {
        TransferChargeCode existing = transferChargeCodeRepository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("Transfer charge code not found"));
        transferChargeCodeRepository.deleteById(existing.getId());
    }
} 