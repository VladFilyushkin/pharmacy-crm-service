package com.vladislav.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

@Embeddable
@Getter
@Setter
public class BaseEntity {

  @CreatedDate
  @Column(name = "created_date")
  private LocalDate createdDate;

  @LastModifiedDate
  @Column(name = "updated_date")
  private LocalDate updatedDate;

  @Column(name = "created_by", length = 32)
  private String createdBy;

  @Column(name = "updated_by", length = 32)
  private String updatedBy;

}
