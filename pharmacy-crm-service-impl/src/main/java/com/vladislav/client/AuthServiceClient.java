package com.vladislav.client;

import com.vladislav.controller.CredentialController;
import org.springframework.cloud.openfeign.FeignClient;


@FeignClient(name = "auth-service")
public interface AuthServiceClient extends CredentialController {

}
