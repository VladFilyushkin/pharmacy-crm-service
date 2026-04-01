package com.vladislav.service.impl;

import static com.vladislav.constants.MessageConstant.PHARMACY_CHAIN_IS_ALREADY_EXISTS_MESSAGE;

import com.vladislav.dto.request.PharmacyChainRq;
import com.vladislav.dto.response.PharmacyChainRs;
import com.vladislav.dto.response.UserInfoRs;
import com.vladislav.entity.PharmacyChain;
import com.vladislav.exception.AlreadyExistsCrmException;
import com.vladislav.mapper.PharmacyChainMapper;
import com.vladislav.repository.PharmacyChainRepository;
import com.vladislav.service.PharmacyChainService;
import com.vladislav.service.UserService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PharmacyChainServiceImpl implements PharmacyChainService {

  private final PharmacyChainRepository pharmacyChainRepository;
  private final PharmacyChainMapper pharmacyChainMapper;
  private final UserService userService;

  @Transactional
  public PharmacyChainRs save(PharmacyChainRq pharmacyChainRq) {
    pharmacyChainRepository.findByShortName(pharmacyChainRq.getShortName())
        .ifPresent(pharmacyChain -> {
          throw new AlreadyExistsCrmException(String.format(PHARMACY_CHAIN_IS_ALREADY_EXISTS_MESSAGE,
              pharmacyChain.getShortName()));
        });
    String userToken = userService.getUserToken(pharmacyChainRq.getInn());
    UserInfoRs userInfoRs = userService.getUserInfo(userToken);
    PharmacyChain pharmacyChain = pharmacyChainMapper.fromDtoToEntity(pharmacyChainRq, userInfoRs);
    PharmacyChain savedPharmacyChain = pharmacyChainRepository.save(pharmacyChain);
    return pharmacyChainMapper.fromEntityToDto(savedPharmacyChain);
  }

  public List<PharmacyChainRs> findAll() {
    List<PharmacyChain> allChains = pharmacyChainRepository.findAll();
    return pharmacyChainMapper.fromEntityListToDtoList(allChains);
  }

}
