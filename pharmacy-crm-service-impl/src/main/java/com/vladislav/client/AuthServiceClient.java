package com.vladislav.client;

import com.vladislav.controller.CredentialController;
import org.springframework.cloud.openfeign.FeignClient;


@FeignClient(
    name = "${feign.name}" ,
    url = "${feign.url}"
)
public interface AuthServiceClient extends CredentialController {

}
