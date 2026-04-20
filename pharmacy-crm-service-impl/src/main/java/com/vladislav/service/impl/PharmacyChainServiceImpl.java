  package com.vladislav.service.impl;

  import com.vladislav.dto.request.PharmacyChainRq;
  import com.vladislav.dto.response.PharmacyChainRs;
  import com.vladislav.dto.response.UserInfoRs;
  import com.vladislav.entity.PharmacyChain;
  import com.vladislav.mapper.PharmacyChainMapper;
  import com.vladislav.repository.PharmacyChainRepository;
  import com.vladislav.service.PharmacyChainService;
  import com.vladislav.service.UserService;
  import java.util.List;
  import java.util.Optional;
  import lombok.RequiredArgsConstructor;
  import lombok.extern.slf4j.Slf4j;
  import org.springframework.stereotype.Service;
  import org.springframework.transaction.annotation.Transactional;

  @Service
  @RequiredArgsConstructor
  @Slf4j
  public class PharmacyChainServiceImpl implements PharmacyChainService {

    private final PharmacyChainRepository pharmacyChainRepository;
    private final PharmacyChainMapper pharmacyChainMapper;
    private final UserService userService;

    @Transactional
    public PharmacyChainRs save(PharmacyChainRq pharmacyChainRq) {
      log.info("Saving pharmacy chain with shortName: {}", pharmacyChainRq.getShortName());
      Optional<PharmacyChain> existingPharmacyChain = pharmacyChainRepository.findByShortName(
          pharmacyChainRq.getShortName());
      if (existingPharmacyChain.isPresent()) {
        log.info("Pharmacy chain with shortName: {} already exists", pharmacyChainRq.getShortName());
        return pharmacyChainMapper.fromEntityToDto(existingPharmacyChain.get());
      }
      String userToken = userService.getUserToken(pharmacyChainRq.getInn());
      UserInfoRs userInfoRs = userService.getUserInfo(userToken);
      PharmacyChain pharmacyChain = pharmacyChainMapper.fromDtoToEntity(pharmacyChainRq, userInfoRs);
      PharmacyChain savedPharmacyChain = pharmacyChainRepository.save(pharmacyChain);
      log.info("Pharmacy chain saved successfully with shortName: {}", pharmacyChainRq.getShortName());
      return pharmacyChainMapper.fromEntityToDto(savedPharmacyChain);
    }

    public List<PharmacyChainRs> findAll() {
      log.info("Getting all pharmacy chains");
      List<PharmacyChain> allChains = pharmacyChainRepository.findAll();
      return pharmacyChainMapper.fromEntityListToDtoList(allChains);
    }

  }
