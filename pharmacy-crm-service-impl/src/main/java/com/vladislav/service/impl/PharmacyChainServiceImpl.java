package com.vladislav.service.impl;

import static com.vladislav.constants.MessageConstant.PHARMACY_CHAIN_NOT_FOUND_MESSAGE;

import com.vladislav.dto.request.PharmacyChainRq;
import com.vladislav.dto.response.PharmacyChainRs;
import com.vladislav.entity.PharmacyChain;
import com.vladislav.mapper.PharmacyChainMapper;
import com.vladislav.repository.PharmacyChainRepository;
import com.vladislav.service.PharmacyChainService;
import jakarta.persistence.EntityExistsException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor

public class PharmacyChainServiceImpl implements PharmacyChainService {

  private final PharmacyChainRepository pharmacyChainRepository;
  private final PharmacyChainMapper pharmacyChainMapper;

  @Transactional
  public PharmacyChainRs save(PharmacyChainRq pharmacyChainRq) {
    pharmacyChainRepository.findByShortName(pharmacyChainRq.getShortName())
        .ifPresent(pharmacyChain -> {
          throw new EntityExistsException(PHARMACY_CHAIN_NOT_FOUND_MESSAGE);
        });
    PharmacyChain pharmacyChain = pharmacyChainMapper.fromDtoToEntity(pharmacyChainRq);
    PharmacyChain savedPharmacyChain = pharmacyChainRepository.save(pharmacyChain);
    return pharmacyChainMapper.fromEntityToDto(savedPharmacyChain);
  }

  public List<PharmacyChainRs> findAll() {
    List<PharmacyChain> allChains = pharmacyChainRepository.findAll();
    return pharmacyChainMapper.fromEntityListToDtoList(allChains);
  }



}
