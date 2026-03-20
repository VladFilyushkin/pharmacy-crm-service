package com.vladislav;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableFeignClients
@EnableJpaAuditing(dateTimeProviderRef = "dateTimeProvider")
public class PharmacyCrmServiceImplApplication {

  public static void main(String[] args) {
    SpringApplication.run(PharmacyCrmServiceImplApplication.class, args);
  }

}
