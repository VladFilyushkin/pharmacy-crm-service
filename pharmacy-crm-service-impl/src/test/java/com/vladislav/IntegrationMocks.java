package com.vladislav;

import com.github.tomakehurst.wiremock.client.WireMock;

public class IntegrationMocks {

  public static void mockGetUserInfo() {
    WireMock.stubFor(WireMock.get("/api/test/user-info/")
        .willReturn(WireMock.aResponse()
            .withStatus(200)
            .withHeader("Content-Type", "application/json")
            .withBodyFile("user-info.json")));
  }

  public static void mockGetToken() {
    WireMock.stubFor(WireMock.get(WireMock.urlMatching("/internal/credential/.+/get-token"))
        .willReturn(WireMock.aResponse()
            .withStatus(200)
            .withHeader("Content-Type", "application/json")
            .withBody("test-token-123")));
  }

}
