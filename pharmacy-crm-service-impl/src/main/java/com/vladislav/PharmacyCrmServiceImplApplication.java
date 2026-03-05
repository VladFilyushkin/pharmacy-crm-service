package com.vladislav;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class PharmacyCrmServiceImplApplication {

  public static void main(String[] args) {
    SpringApplication.run(PharmacyCrmServiceImplApplication.class, args);
  }

}
