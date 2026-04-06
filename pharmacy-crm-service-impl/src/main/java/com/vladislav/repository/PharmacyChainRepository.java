package com.vladislav.repository;

import com.vladislav.entity.PharmacyChain;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PharmacyChainRepository extends JpaRepository<PharmacyChain, UUID> {

  Optional<PharmacyChain> findByShortName(String shortName);
  Long countByShortName(String shortName);
}
