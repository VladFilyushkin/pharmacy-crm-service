package com.vladislav.service;

import com.vladislav.dto.request.PharmacyChainRq;
import com.vladislav.dto.response.PharmacyChainRs;
import java.util.List;

public interface PharmacyChainService {

  PharmacyChainRs save(PharmacyChainRq pharmacyChainRq);
  List<PharmacyChainRs> findAll();

}
