package com.vladislav.client;

import com.vladislav.dto.response.UserInfoRs;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class UserInfoClient {

  private final RestTemplate restTemplate;

  @Value("${pharmacy-service.external-api.user-api.user-info}")
  private String userInfoUrl;

  public UserInfoRs getUserInfo(String token) {
    HttpHeaders header = new HttpHeaders();
    header.set(HttpHeaders.AUTHORIZATION, token);
    HttpEntity<Void> httpEntity = new HttpEntity<>(header);
    return restTemplate.exchange(
        userInfoUrl,
        HttpMethod.GET,
        httpEntity,
        UserInfoRs.class).getBody();
  }

}
