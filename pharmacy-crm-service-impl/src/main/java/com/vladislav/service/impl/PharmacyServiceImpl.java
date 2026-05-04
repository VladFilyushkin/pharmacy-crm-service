package com.vladislav.service.impl;

import static com.vladislav.constants.KafkaTopic.PHARMACY_CREATED;
import static com.vladislav.constants.MessageConstant.PHARMACY_ALREADY_EXISTS_MESSAGE;
import static com.vladislav.constants.MessageConstant.PHARMACY_CHAIN_NOT_FOUND_MESSAGE;
import static com.vladislav.constants.MessageConstant.PHARMACY_NOT_FOUND_MESSAGE;

import com.vladislav.constants.MessageService;
import com.vladislav.dto.event.PharmacyEvent;
import com.vladislav.dto.request.PharmacyRq;
import com.vladislav.dto.request.UpdatedPharmacyRq;
import com.vladislav.dto.response.PharmacyRs;
import com.vladislav.dto.response.UserInfoRs;
import com.vladislav.entity.Pharmacy;
import com.vladislav.entity.PharmacyChain;
import com.vladislav.exception.BadRequestException;
import com.vladislav.exception.NotFoundCrmException;
import com.vladislav.kafka.PharmacyKafkaProducer;
import com.vladislav.mapper.PharmacyMapper;
import com.vladislav.repository.PharmacyChainRepository;
import com.vladislav.repository.PharmacyRepository;
import com.vladislav.service.PharmacyService;
import com.vladislav.service.UserService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PharmacyServiceImpl implements PharmacyService {

  private final PharmacyRepository pharmacyRepository;
  private final PharmacyChainRepository pharmacyChainRepository;
  private final PharmacyMapper pharmacyMapper;
  private final UserService userService;
  private final PharmacyKafkaProducer kafkaProducer;

  @Transactional
  public PharmacyRs save(PharmacyRq pharmacyRq) {
    log.info("Saving pharmacy with inn: {}", pharmacyRq.getInn());
    PharmacyChain pharmacyChain = pharmacyChainRepository.findById(
        pharmacyRq.getPharmacyChainId()).orElseThrow(() -> {
      log.error(String.format(PHARMACY_CHAIN_NOT_FOUND_MESSAGE, pharmacyRq.getInn()));
      return new NotFoundCrmException(
          MessageService.pharmacyChainIdNotFound(pharmacyRq.getPharmacyChainId()));
    });
    pharmacyRepository.findByInn(pharmacyRq.getInn()).ifPresent(pharmacy -> {
      log.error(String.format(PHARMACY_NOT_FOUND_MESSAGE, pharmacy.getInn()));
      throw new BadRequestException(
          String.format(PHARMACY_ALREADY_EXISTS_MESSAGE, pharmacy.getInn()));
    });
    String token = userService.getUserToken(pharmacyRq.getInn());
    UserInfoRs userInfoRs = userService.getUserInfo(token);
    Pharmacy pharmacy = pharmacyMapper.fromDtoToEntity(pharmacyRq, pharmacyChain, userInfoRs);
    Pharmacy savedPharmacy = pharmacyRepository.save(pharmacy);
    kafkaProducer.sendEvent(PHARMACY_CREATED, PharmacyEvent.builder()
            .pharmacyId(savedPharmacy.getId())
            .inn(savedPharmacy.getInn())
            .eventType("CREATED")
            .build());
    log.info("User info from external API: {}", userInfoRs);
    log.info("Pharmacy saved successfully with inn: {}", pharmacyRq.getInn());
    return pharmacyMapper.fromEntityToDto(savedPharmacy);
  }

  public PharmacyRs findById(UUID id) {
    log.info("Getting pharmacy by id: {}", id);
    Pharmacy pharmacy = pharmacyRepository.findById(id).orElseThrow(() -> {
      log.error(String.format(PHARMACY_NOT_FOUND_MESSAGE, id));
      return new NotFoundCrmException(String.format(PHARMACY_NOT_FOUND_MESSAGE, id));
    });
    return pharmacyMapper.fromEntityToDto(pharmacy);
  }

  @Transactional
  public PharmacyRs update(UUID id, UpdatedPharmacyRq pharmacyRq) {
    log.info("Updating pharmacy with id: {}", id);
    Pharmacy pharmacy = pharmacyRepository.findById(id).orElseThrow(() -> {
      log.error(String.format(PHARMACY_NOT_FOUND_MESSAGE, id));
      return new NotFoundCrmException(String.format(PHARMACY_NOT_FOUND_MESSAGE, id));
    });
    pharmacyMapper.updatePharmacyFromDto(pharmacyRq, pharmacy);
    return pharmacyMapper.fromEntityToDto(pharmacyRepository.save(pharmacy));
  }

  @Transactional
  public void delete(UUID id) {
    log.info("Deleting pharmacy with id: {}", id);
    pharmacyRepository.findById(id).orElseThrow(() -> {
      log.error(String.format(PHARMACY_NOT_FOUND_MESSAGE, id));
      return new NotFoundCrmException(String.format(PHARMACY_NOT_FOUND_MESSAGE, id));
    });
    pharmacyRepository.deleteById(id);
  }

  public List<PharmacyRs> findByPharmacyChainId(UUID id) {
    log.info("Getting pharmacies by chain id: {}", id);
    pharmacyChainRepository.findById(id).orElseThrow(() -> {
      log.error(String.format(PHARMACY_NOT_FOUND_MESSAGE, id));
      return new NotFoundCrmException(String.format(PHARMACY_CHAIN_NOT_FOUND_MESSAGE, id));
    });
    List<Pharmacy> pharmaciesList = pharmacyRepository.findByPharmacyChainId(id);
    return pharmacyMapper.fromEntityListToDtoList(pharmaciesList);
  }

}
