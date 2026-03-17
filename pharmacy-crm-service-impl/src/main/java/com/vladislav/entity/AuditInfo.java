package com.vladislav.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

@Embeddable
@Getter
@Setter
public class AuditInfo {

  @Column(name = "created_date",nullable = false, updatable = false)
  @CreatedDate
  private OffsetDateTime createdDate;

  @Column(name = "updated_date",nullable = false)
  @LastModifiedDate
  private OffsetDateTime updatedDate;

  @CreatedBy
  @Column(name = "created_by", length = 32, nullable = false, updatable = false)
  private String createdBy;

  @LastModifiedBy
  @Column(name = "updated_by", length = 32, nullable = false)
  private String updatedBy;

}
