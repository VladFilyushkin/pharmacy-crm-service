package com.vladislav.config;

import com.vladislav.interceptor.stub.StubInterceptor;
import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {

  @Bean
  @Profile("dev")
  public RestTemplate restTemplate(StubInterceptor stubInterceptor) {
    RestTemplate restTemplate = new RestTemplate();
    restTemplate.setInterceptors(List.of(stubInterceptor));
    return restTemplate;
  }

}
