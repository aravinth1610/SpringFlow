package com.springflow.customers.util;

import com.springflow.customers.entity.Code;
import com.springflow.customers.repo.CodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CodeUtil {

    private final CodeRepository codeRepository;

    public Code findCode(String value, String codeType) {

        return codeRepository.findByCodeIgnoreCaseAndCodeTypeIgnoreCase(value, codeType).or(() -> codeRepository.findByCodeNameIgnoreCaseAndCodeTypeIgnoreCase(value, codeType)).orElseThrow(() -> new IllegalArgumentException(codeType + " not found: " + value));
    }
}