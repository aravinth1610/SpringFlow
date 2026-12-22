package com.springflow.unicore.shared;

import com.springflow.unicore.util.ApplicationUtil;
import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component("auditProvider")
public class AuditProvider implements AuditorAware<Long> {

    @Override
    public Optional<Long> getCurrentAuditor() {
//        AuditInfo info = AuditContextHolder.getCurrentAuditInfo();
//        if (info == null && info.getUserId() == null) {
//            throw new ApiException(ApiErrorCode.USER_ID_NOT_FOUND);
//        }
//        return Optional.of(info.getUserId());
        return Optional.of(Long.valueOf(ApplicationUtil.getLoggedInUser()));
    }

}
