package com.vladislav.repository;

import com.vladislav.entity.PharmacyToken;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PharmacyTokenRepository extends JpaRepository<PharmacyToken, UUID> {

}
