package com.vladislav.listener;

import com.vladislav.audit.AuditorAwareImpl;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuditListener {

  private final AuditorAwareImpl auditorAwareImpl;


  @PrePersist
  public void prePersist(Object entity) {
    if (entity instanceof Auditable auditable) {
      auditable.getBaseEntity().setCreatedDate(LocalDate.now());
      auditable.getBaseEntity().setUpdatedDate(LocalDate.now());
      auditable.getBaseEntity().setCreatedBy(auditorAwareImpl.getCurrentAuditor().orElse(null));
      auditable.getBaseEntity().setUpdatedBy(auditorAwareImpl.getCurrentAuditor().orElse(null));

    }
  }

  @PreUpdate
  public void preUpdate(Object entity) {
    if (entity instanceof Auditable auditable) {
      auditable.getBaseEntity().setUpdatedDate(LocalDate.now());
      auditable.getBaseEntity().setUpdatedBy(auditorAwareImpl.getCurrentAuditor().orElse(null));
    }
  }
}