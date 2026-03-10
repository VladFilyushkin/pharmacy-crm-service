package com.vladislav.interceptor.stub;

import java.io.IOException;
import java.util.Map;
import java.util.Map.Entry;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.mock.http.client.MockClientHttpResponse;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
@RequiredArgsConstructor
public class StubInterceptor implements ClientHttpRequestInterceptor {

  private static final Map<String,String> ENDPOINT_RESPONSE = Map.of(
      "/api/test/user-info/","stub/user-info.json");

  @Override
  public ClientHttpResponse intercept(HttpRequest request, byte[] body,
      ClientHttpRequestExecution execution) throws IOException {
    String stubUrl = ENDPOINT_RESPONSE.entrySet().stream()
        .filter(entry -> request.getURI().getPath().startsWith(entry.getKey()))
        .map(Entry::getValue)
        .findFirst()
        .orElseThrow();
    ClassPathResource classPathResource = new ClassPathResource(stubUrl);
      byte[] response = classPathResource.getContentAsByteArray();
    MockClientHttpResponse mockClientHttpResponse = new MockClientHttpResponse(response,
        HttpStatus.OK);
    mockClientHttpResponse.getHeaders().setContentType(MediaType.APPLICATION_JSON);
    return mockClientHttpResponse;
  }

}
