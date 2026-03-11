package com.vladislav.entity;

import com.vladislav.listener.AuditListener;
import com.vladislav.listener.Auditable;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@EntityListeners(AuditListener.class)
@Entity
@Table(name = "pharmacy")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Pharmacy implements Auditable {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(name = "address", nullable = false)
  private String address;

  @Column(name = "name", nullable = false)
  private String name;

  @Column(name = "inn", nullable = false)
  private Long inn;

  @Column(name = "category", nullable = false)
  private String category;

  @Column(name = "juridical_form", nullable = false)
  private String juridicalForm;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "pharmacy_chain_id")
  private PharmacyChain pharmacyChain;

  @OneToOne(fetch =  FetchType.LAZY)
  @JoinColumn(name = "pharmacy_token_id")
  private PharmacyToken  pharmacyToken;

  @Embedded
  private BaseEntity baseEntity = new BaseEntity();

}
