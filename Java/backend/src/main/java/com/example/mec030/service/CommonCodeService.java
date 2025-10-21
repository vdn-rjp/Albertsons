package com.example.mec030.service;

import com.example.mec030.model.CommonCode;
import com.example.mec030.repository.CommonCodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.dao.DuplicateKeyException;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Service
public class CommonCodeService {
    private final CommonCodeRepository commonCodeRepository;

    @Autowired
    public CommonCodeService(CommonCodeRepository commonCodeRepository) {
        this.commonCodeRepository = commonCodeRepository;
    }

    public List<CommonCode> getAllCommonCodes() {
        return commonCodeRepository.findAll();
    }

    public Optional<CommonCode> getCommonCodeByCode(String commonCode) {
        return commonCodeRepository.findByCommonCode(commonCode);
    }

    public CommonCode createCommonCode(@Valid CommonCode commonCode) {
        if (commonCodeRepository.existsByCommonCode(commonCode.getCommonCode())) {
            throw new DuplicateKeyException("Common code already exists");
        }
        return commonCodeRepository.save(commonCode);
    }

    public CommonCode updateCommonCode(String commonCode, @Valid CommonCode updatedCommonCode) {
        CommonCode existing = commonCodeRepository.findByCommonCode(commonCode)
                .orElseThrow(() -> new IllegalArgumentException("Common code not found"));
        updatedCommonCode.setId(existing.getId());
        return commonCodeRepository.save(updatedCommonCode);
    }

    public void deleteCommonCode(String commonCode) {
        CommonCode existing = commonCodeRepository.findByCommonCode(commonCode)
                .orElseThrow(() -> new IllegalArgumentException("Common code not found"));
        commonCodeRepository.deleteById(existing.getId());
    }
} 