package com.vladislav.service;

import com.vladislav.dto.request.PharmacyRq;
import com.vladislav.dto.request.UpdatedPharmacyRq;
import com.vladislav.dto.response.PharmacyRs;
import java.util.List;
import java.util.UUID;

public interface PharmacyService {

  PharmacyRs save(PharmacyRq pharmacyRq);
  PharmacyRs findById(UUID id);
  PharmacyRs update(UUID id, UpdatedPharmacyRq pharmacyRq);
  void delete(UUID id);
  List<PharmacyRs> findByPharmacyChainId(UUID id);

}
