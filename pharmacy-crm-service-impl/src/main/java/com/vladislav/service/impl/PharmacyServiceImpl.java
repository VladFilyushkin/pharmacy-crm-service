package com.vladislav.service.impl;

import com.vladislav.dto.request.PharmacyRq;
import com.vladislav.dto.response.PharmacyRs;
import com.vladislav.entity.Pharmacy;
import com.vladislav.entity.PharmacyChain;
import com.vladislav.mapper.PharmacyMapper;
import com.vladislav.repository.PharmacyChainRepository;
import com.vladislav.repository.PharmacyRepository;
import com.vladislav.service.PharmacyService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PharmacyServiceImpl implements PharmacyService {

  private final PharmacyRepository pharmacyRepository;
  private final PharmacyChainRepository pharmacyChainRepository;
  private final PharmacyMapper pharmacyMapper;

  public PharmacyRs save(PharmacyRq pharmacyRq) {
    PharmacyChain pharmacyChain = pharmacyChainRepository.findById(
            pharmacyRq.getPharmacyChainId())
        .orElseThrow(() ->
            new EntityNotFoundException("Pharmacy Chain Not Found"));

    Pharmacy pharmacy = pharmacyMapper.dtoToEntity(pharmacyRq, pharmacyChain);
    Pharmacy savedPharmacy = pharmacyRepository.save(pharmacy);
    return pharmacyMapper.entityToDto(savedPharmacy);
  }

}
