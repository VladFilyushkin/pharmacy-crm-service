package com.vladislav.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.UUID;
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
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(name = "token", nullable = false)
  private String token;

  @Column(name = "expired_date", nullable = false)
  private LocalDate expiredDate;

  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "pharmacy_id")
  private Pharmacy pharmacy;

}
