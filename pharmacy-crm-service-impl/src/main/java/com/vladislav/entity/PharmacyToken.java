package com.vladislav.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "pharmacy_token")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PharmacyToken {

  @Id
  private Long inn;

  @Column(name = "token", nullable = false)
  private String token;

  @Column(name = "expired_date", nullable = false)
  private LocalDate expiredDate;

}
