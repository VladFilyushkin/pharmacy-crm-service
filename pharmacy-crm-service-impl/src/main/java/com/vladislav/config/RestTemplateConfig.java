package com.vladislav.config;

import com.vladislav.interceptor.MockApiInterceptor;
import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {

  @Bean
  @Profile("dev")
  public RestTemplate restTemplate(MockApiInterceptor apiInterceptor) {
    RestTemplate restTemplate = new RestTemplate();
    restTemplate.setInterceptors(List.of(apiInterceptor));
    return restTemplate;
  }

}
