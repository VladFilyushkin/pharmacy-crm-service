package com.vladislav.interceptor;

import java.io.IOException;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.mock.http.client.MockClientHttpResponse;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
@RequiredArgsConstructor
public class MockApiInterceptor implements ClientHttpRequestInterceptor {

  @Override
  public ClientHttpResponse intercept(HttpRequest request, byte[] body,
      ClientHttpRequestExecution execution) throws IOException {
    if (request.getURI().getPath().contains("/api/test/user-info/")) {
      ClassPathResource classPathResource = new ClassPathResource("stub/user-info.json");
      byte[] response = classPathResource.getContentAsByteArray();
      return new MockClientHttpResponse(response, HttpStatus.OK);
    }
    return execution.execute(request, body);
  }

}
