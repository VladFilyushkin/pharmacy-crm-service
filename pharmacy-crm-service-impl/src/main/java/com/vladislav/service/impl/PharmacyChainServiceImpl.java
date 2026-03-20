package com.vladislav.service.impl;

import static com.vladislav.constants.MessageConstant.PHARMACY_CHAIN_IS_ALREADY_EXISTS_MESSAGE;

import com.vladislav.client.AuthServiceClient;
import com.vladislav.client.UserInfoClient;
import com.vladislav.dto.request.PharmacyChainRq;
import com.vladislav.dto.response.PharmacyChainRs;
import com.vladislav.dto.response.UserInfoRs;
import com.vladislav.entity.PharmacyChain;
import com.vladislav.entity.PharmacyToken;
import com.vladislav.mapper.PharmacyChainMapper;
import com.vladislav.mapper.PharmacyTokenMapper;
import com.vladislav.repository.PharmacyChainRepository;
import com.vladislav.repository.PharmacyTokenRepository;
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
  private final UserInfoClient userInfoClient;
  private final AuthServiceClient  authServiceClient;
  private final PharmacyTokenMapper pharmacyTokenMapper;
  private final PharmacyTokenRepository pharmacyTokenRepository;

  @Transactional
  public PharmacyChainRs save(PharmacyChainRq pharmacyChainRq) {
    pharmacyChainRepository.findByShortName(pharmacyChainRq.getShortName())
        .ifPresent(pharmacyChain -> {
          throw new EntityExistsException(String.format(PHARMACY_CHAIN_IS_ALREADY_EXISTS_MESSAGE,
              pharmacyChain.getShortName()));
        });
    String token = authServiceClient.getToken(pharmacyChainRq.getInn());
    UserInfoRs userInfoRs = userInfoClient.getUserInfo(token);
    PharmacyChain pharmacyChain = pharmacyChainMapper.fromDtoToEntity(pharmacyChainRq, userInfoRs);
    PharmacyChain savedPharmacyChain = pharmacyChainRepository.save(pharmacyChain);
    PharmacyToken pharmacyToken = pharmacyTokenMapper.fromStringToEntity(token, pharmacyChain);
    pharmacyTokenRepository.save(pharmacyToken);
    return pharmacyChainMapper.fromEntityToDto(savedPharmacyChain);
  }

  public List<PharmacyChainRs> findAll() {
    List<PharmacyChain> allChains = pharmacyChainRepository.findAll();
    return pharmacyChainMapper.fromEntityListToDtoList(allChains);
  }

}
