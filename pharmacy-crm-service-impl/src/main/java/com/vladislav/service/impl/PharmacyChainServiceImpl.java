package com.vladislav.service.impl;

import com.vladislav.dto.request.PharmacyChainRq;
import com.vladislav.dto.response.PharmacyChainRs;
import com.vladislav.entity.PharmacyChain;
import com.vladislav.mapper.PharmacyChainMapper;
import com.vladislav.repository.PharmacyChainRepository;
import com.vladislav.service.PharmacyChainService;
import jakarta.persistence.EntityExistsException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PharmacyChainServiceImpl implements PharmacyChainService {

  private final PharmacyChainRepository pharmacyChainRepository;
  private final PharmacyChainMapper pharmacyChainMapper;


  public PharmacyChainRs save(PharmacyChainRq pharmacyChainRq){
    pharmacyChainRepository.findByShortName(pharmacyChainRq.getShortName())
        .ifPresent(pharmacyChain -> {
          throw new EntityExistsException("Pharmacy chain already exists");
        });
    PharmacyChain pharmacyChain = pharmacyChainMapper.dtoToEntity(pharmacyChainRq);
    PharmacyChain savedPharmacyChain = pharmacyChainRepository.save(pharmacyChain);
    return pharmacyChainMapper.entityToDto(savedPharmacyChain);
  }
}
