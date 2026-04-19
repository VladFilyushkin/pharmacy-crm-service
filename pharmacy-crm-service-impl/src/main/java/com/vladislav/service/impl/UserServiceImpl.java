package com.vladislav.service.impl;

import com.vladislav.client.AuthServiceClient;
import com.vladislav.client.UserInfoClient;
import com.vladislav.dto.UpdateTokenRq;
import com.vladislav.dto.response.UserInfoRs;
import com.vladislav.entity.PharmacyToken;
import com.vladislav.mapper.PharmacyTokenMapper;
import com.vladislav.repository.PharmacyTokenRepository;
import com.vladislav.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

  private final AuthServiceClient authServiceClient;
  private final PharmacyTokenMapper pharmacyTokenMapper;
  private final PharmacyTokenRepository pharmacyTokenRepository;
  private final UserInfoClient userInfoClient;


  @Transactional(propagation = Propagation.REQUIRES_NEW)
  @Override
  @Cacheable(cacheNames = "userToken",key = "#inn")
  public String getUserToken(Long inn) {
    log.info("Calling auth-service for inn: {}", inn);
    String token = authServiceClient.getToken(inn);
    log.info("Received token: {}", token);
    PharmacyToken pharmacyToken = pharmacyTokenMapper.fromStringToEntity(token, inn);
    return pharmacyTokenRepository.save(pharmacyToken).getToken();
  }

  @Override
  public UserInfoRs getUserInfo(String token) {
    log.info("Calling user-info for user by token: {}", token);
    return userInfoClient.getUserInfo(token);
  }

  @Override
  public String getTokenByInn(Long inn){
    log.info("Getting token by inn: {}", inn);
    return authServiceClient.getToken(inn);
  }

  @Override
  @CacheEvict(cacheNames = "userToken",allEntries = true)
  public String updateToken(UpdateTokenRq updateTokenRq) {
    log.info("Updating token for inn: {}", updateTokenRq.getInn());
    log.info("Evicting userToken cache");
    log.info("Updating token: {}", updateTokenRq);
    log.info("Token updated successfully for inn: {}", updateTokenRq.getInn());
    return authServiceClient.updateToken(updateTokenRq);
  }


}
