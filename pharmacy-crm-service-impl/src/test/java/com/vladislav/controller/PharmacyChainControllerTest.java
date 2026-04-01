package com.vladislav.controller;

import static com.vladislav.IntegrationMocks.mockGetUserInfo;
import static com.vladislav.IntegrationMocks.mockGetToken;
import static com.vladislav.TestData.getPharmacyChainRqBody;
import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;


import com.vladislav.dto.response.PharmacyChainRs;
import com.vladislav.repository.PharmacyChainRepository;
import io.restassured.http.ContentType;
import lombok.SneakyThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

class PharmacyChainControllerTest extends AbstractIntegrationControllerTest {

  @Autowired
  private PharmacyChainRepository pharmacyChainRepository;

  @BeforeEach
  void setUp() {
    mockGetToken();
    mockGetUserInfo();
  }

  @Test
  @SneakyThrows
  void saveTest() {
    var response = given()
        .header("Content-Type", "customHeader")
        .contentType(ContentType.JSON)
        .body(getPharmacyChainRqBody())
        .when()
        .post("/v1/pharmacy-chain/save")
        .then()
        .assertThat()
        .statusCode(200)
        .extract()
        .as(PharmacyChainRs.class);
    var saved = pharmacyChainRepository.findByShortName(response.getShortName());
    assertThat(saved).isPresent();
    assertThat(saved.get().getInn()).isEqualTo(response.getInn());
    assertThat(saved.get().getShortName()).isEqualTo(response.getShortName());
    assertThat(saved.get().getAddress()).isEqualTo(response.getAddress());
    assertThat(saved.get().getLocale()).isEqualTo(response.getLocale());
    assertThat(saved.get().getJuridicalForm()).isEqualTo(response.getJuridicalForm());
    assertThat(saved.get().getJuridicalName()).isEqualTo(response.getJuridicalName());
  }

  @Test
  @SneakyThrows
  void saveWhenShortNameAlreadyExistsTest() {
    given()
        .header("Content-Type", "customHeader")
        .contentType(ContentType.JSON)
        .body(getPharmacyChainRqBody())
        .when()
        .post("/v1/pharmacy-chain/save")
        .then()
        .assertThat()
        .statusCode(409);
  }


  @Test
  @SneakyThrows
  void getAllTest() {
    var response = given()
        .when()
        .get("/v1/pharmacy-chain/get-all")
        .then()
        .assertThat()
        .statusCode(200)
        .extract()
        .as(PharmacyChainRs[].class);
    assertThat(response).hasSize(1);
    assertThat(response[0].getShortName()).isEqualTo(getPharmacyChainRqBody().getShortName());
  }

}
