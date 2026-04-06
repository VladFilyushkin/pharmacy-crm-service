package com.vladislav.repository;

import com.vladislav.entity.Pharmacy;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PharmacyRepository extends JpaRepository<Pharmacy, UUID> {

  List<Pharmacy> findByPharmacyChainId(UUID id);
  Optional<Pharmacy> findByInn(Long inn);

}
