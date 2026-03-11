package com.vladislav.entity;

import com.vladislav.listener.AuditListener;
import com.vladislav.listener.Auditable;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@EntityListeners(AuditListener.class)
@Entity
@Table(name = "pharmacy_chain")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PharmacyChain implements Auditable {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(name = "address", nullable = false)
  private String address;

  @Column(name = "locale", nullable = false)
  private Boolean locale = false;

  @Column(name = "short_name", nullable = false)
  private String shortName;

  @Column(name = "juridical_name", nullable = false)
  private String juridicalName;

  @Column(name = "juridical_form", nullable = false)
  private String juridicalForm;

  @Column(name = "region")
  private String region;

  @OneToMany(mappedBy = "pharmacyChain")
  private List<Pharmacy> pharmacies;

  @Embedded
  private BaseEntity baseEntity = new BaseEntity();

}
