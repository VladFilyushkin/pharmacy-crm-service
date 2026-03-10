package com.vladislav.service.impl;

import static com.vladislav.constants.MessageConstant.PHARMACY_CHAIN_NOT_FOUND_MESSAGE;
import static com.vladislav.constants.MessageConstant.PHARMACY_NOT_FOUND_MESSAGE;

import com.vladislav.client.AuthServiceClient;
import com.vladislav.dto.request.PharmacyRq;
import com.vladislav.dto.request.UpdatedPharmacyRq;
import com.vladislav.dto.response.PharmacyRs;
import com.vladislav.dto.response.UserInfoRs;
import com.vladislav.entity.Pharmacy;
import com.vladislav.entity.PharmacyChain;
import com.vladislav.entity.PharmacyToken;
import com.vladislav.exception.NotFoundCrmException;
import com.vladislav.mapper.PharmacyMapper;
import com.vladislav.mapper.PharmacyTokenMapper;
import com.vladislav.repository.PharmacyChainRepository;
import com.vladislav.repository.PharmacyRepository;
import com.vladislav.repository.PharmacyTokenRepository;
import com.vladislav.service.PharmacyService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
@Slf4j
public class PharmacyServiceImpl implements PharmacyService {

  private final PharmacyRepository pharmacyRepository;
  private final PharmacyChainRepository pharmacyChainRepository;
  private final PharmacyMapper pharmacyMapper;
  private final AuthServiceClient authServiceClient;
  private final PharmacyTokenRepository pharmacyTokenRepository;
  private final PharmacyTokenMapper pharmacyTokenMapper;
  private final RestTemplate restTemplate;

  @Value("${pharmacy-service.external-api.user-api.user-info}")
  private String userInfoUrl;

  @Transactional
  public PharmacyRs save(PharmacyRq pharmacyRq) {
    PharmacyChain pharmacyChain = pharmacyChainRepository.findById(
            pharmacyRq.getPharmacyChainId()).orElseThrow(() ->
            new NotFoundCrmException(String.format(PHARMACY_CHAIN_NOT_FOUND_MESSAGE, pharmacyRq.getPharmacyChainId())));
    Pharmacy pharmacy = pharmacyMapper.fromDtoToEntity(pharmacyRq, pharmacyChain);
    Pharmacy savedPharmacy = pharmacyRepository.save(pharmacy);
    String token = authServiceClient.getToken(savedPharmacy.getId());
    PharmacyToken pharmacyToken = pharmacyTokenMapper.fromStringToEntity(token);
    PharmacyToken savedPharmacyToken = pharmacyTokenRepository.save(pharmacyToken);
    savedPharmacy.setPharmacyToken(savedPharmacyToken);
    HttpHeaders header = new HttpHeaders();
    header.set(HttpHeaders.AUTHORIZATION, token);
    HttpEntity<Void> httpEntity = new HttpEntity<>(header);
    UserInfoRs userInfoRs = restTemplate.exchange(
        userInfoUrl,
        HttpMethod.GET,
        httpEntity,
        UserInfoRs.class).getBody();
    log.info("User info from external API: {}", userInfoRs);
    return pharmacyMapper.fromEntityToDto(savedPharmacy);
  }

  public PharmacyRs findById(UUID id) {
    Pharmacy pharmacy = pharmacyRepository.findById(id).orElseThrow(() ->
        new NotFoundCrmException(String.format(PHARMACY_NOT_FOUND_MESSAGE, id)));
    return pharmacyMapper.fromEntityToDto(pharmacy);
  }

  @Transactional
  public PharmacyRs update(UUID id, UpdatedPharmacyRq pharmacyRq) {
    Pharmacy pharmacy = pharmacyRepository.findById(id).orElseThrow(() ->
        new NotFoundCrmException(String.format(PHARMACY_NOT_FOUND_MESSAGE, id)));
    pharmacyMapper.updatePharmacyFromDto(pharmacyRq, pharmacy);
    return pharmacyMapper.fromEntityToDto(pharmacyRepository.save(pharmacy));
  }

  @Transactional
  public void delete(UUID id) {
    pharmacyRepository.findById(id).orElseThrow(() ->
        new NotFoundCrmException(String.format(PHARMACY_NOT_FOUND_MESSAGE, id)));
    pharmacyRepository.deleteById(id);
  }

  public List<PharmacyRs> findByPharmacyChainId(UUID id) {
    pharmacyChainRepository.findById(id).orElseThrow(() ->
        new NotFoundCrmException(String.format(PHARMACY_CHAIN_NOT_FOUND_MESSAGE, id)));
    List<Pharmacy> pharmaciesList = pharmacyRepository.findByPharmacyChainId(id);
    return  pharmacyMapper.fromEntityListToDtoList(pharmaciesList);
  }

}
