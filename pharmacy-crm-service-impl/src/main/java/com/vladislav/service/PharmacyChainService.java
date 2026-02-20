package com.vladislav.service;

import com.vladislav.dto.request.PharmacyChainRq;
import com.vladislav.dto.response.PharmacyChainRs;


public interface PharmacyChainService {

  PharmacyChainRs save(PharmacyChainRq pharmacyChainRq);

}
