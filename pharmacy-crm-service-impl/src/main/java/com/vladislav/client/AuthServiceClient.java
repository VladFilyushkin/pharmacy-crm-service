package com.vladislav.client;

import java.util.UUID;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
    name = "auth-service" ,
    url = "http://localhost:8081"
)
public interface AuthServiceClient {

  @GetMapping("/v1/credential/{pharmacyId}/get-token")
  String getToken(@PathVariable UUID pharmacyId);

}
