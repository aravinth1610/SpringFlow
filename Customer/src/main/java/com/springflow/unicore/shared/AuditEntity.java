package com.springflow.unicore.shared;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;

@Getter
@Setter
@MappedSuperclass
@EntityListeners({AuditingEntityListener.class})
public class AuditEntity {

    @CreatedBy
    @Column(name = "CREATED_BY", updatable = false, nullable = false)
    @JsonIgnore
    private Long createdBy;

    @CreatedDate
    @Column(name = "CREATED_DATE", updatable = false, nullable = false)
    @JsonIgnore
    private LocalDateTime createdOn;

    @LastModifiedBy
    @Column(name = "LAST_MODIFIED_BY",insertable = false)
    @JsonIgnore
    private Long lastModifiedBy;

    @LastModifiedDate
    @Column(name = "LAST_MODIFIED_DATE", insertable = false)
    @JsonIgnore
    private LocalDateTime lastModifiedOn;

    @Column(name = "DELETEFLAG")
    private Long deletedFlag = 0L;

    @Column(name = "IPADDRESS")
    @JsonIgnore
    private String ipAddress;

    @Column(name = "USERIPADDRESS")
    @JsonIgnore
    private String userIpAddress;

    @Column(name = "ORG_ID")
    private Long orgId;

    @PrePersist
    @PreUpdate
    private void setIpAddresses() {

        ServletRequestAttributes attributes =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

        if (attributes == null) {
            return;
        }

        HttpServletRequest request = attributes.getRequest();

        this.ipAddress = request.getLocalAddr();
        this.userIpAddress = request.getRemoteAddr();
    }

}
