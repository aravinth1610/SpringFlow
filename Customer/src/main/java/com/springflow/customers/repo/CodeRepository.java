package com.springflow.customers.repo;

import com.springflow.customers.entity.Code;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CodeRepository
        extends JpaRepository<Code, Long> {

    Optional<Code> findByCodeIgnoreCaseAndCodeTypeIgnoreCase(
            String code,
            String codeType
    );

    Optional<Code> findByCodeNameIgnoreCaseAndCodeTypeIgnoreCase(
            String codeName,
            String codeType
    );
}