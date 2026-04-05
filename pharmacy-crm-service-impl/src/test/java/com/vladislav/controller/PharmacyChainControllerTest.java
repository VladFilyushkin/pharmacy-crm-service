package com.vladislav.controller;

import static com.vladislav.IntegrationMocks.mockGetToken;
import static com.vladislav.IntegrationMocks.mockGetUserInfo;
import static com.vladislav.TestData.getPharmacyChainRqBody;
import static com.vladislav.TestData.getUserInfoBody;
import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.vladislav.dto.request.PharmacyChainRq;
import com.vladislav.dto.response.PharmacyChainRs;
import com.vladislav.entity.PharmacyChain;
import com.vladislav.mapper.PharmacyChainMapper;
import com.vladislav.repository.PharmacyChainRepository;
import io.restassured.http.ContentType;
import lombok.SneakyThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

class PharmacyChainControllerTest extends AbstractIntegrationControllerTest {

  @Autowired
  private PharmacyChainRepository pharmacyChainRepository;
  @Autowired
  private PharmacyChainMapper pharmacyChainMapper;

  private PharmacyChainRq pharmacyChainRq;

  @BeforeEach
  @SneakyThrows
  void setUp() {
    pharmacyChainRepository.deleteAll();
    pharmacyChainRq = getPharmacyChainRqBody();
  }

  @Test
  @SneakyThrows
  void saveTest() {
    mockGetToken();
    mockGetUserInfo();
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
    PharmacyChain existingPharmacyChain = saved.get();
    assertEquals(pharmacyChainRq.getInn(), existingPharmacyChain.getInn());
    assertEquals(pharmacyChainRq.getShortName(), existingPharmacyChain.getShortName());
    assertEquals(pharmacyChainRq.getAddress(), existingPharmacyChain.getAddress());
    assertEquals(pharmacyChainRq.getLocale(), existingPharmacyChain.getLocale());
    assertEquals(pharmacyChainRq.getJuridicalForm(), existingPharmacyChain.getJuridicalForm());
    assertEquals(pharmacyChainRq.getJuridicalName(), existingPharmacyChain.getJuridicalName());
    assertEquals(pharmacyChainRq.getInn(), response.getInn());
    assertEquals(pharmacyChainRq.getShortName(), response.getShortName());
    assertEquals(pharmacyChainRq.getAddress(), response.getAddress());
    assertEquals(pharmacyChainRq.getLocale(), response.getLocale());
    assertEquals(pharmacyChainRq.getJuridicalForm(), response.getJuridicalForm());
    assertEquals(pharmacyChainRq.getJuridicalName(), response.getJuridicalName());
  }

  @Test
  @SneakyThrows
  void saveWhenShortNameAlreadyExistsTest() {
    var savedPharmacyChain = pharmacyChainRepository.save(
        pharmacyChainMapper.fromDtoToEntity(pharmacyChainRq, getUserInfoBody()));
    given()
        .header("Content-Type", "customHeader")
        .contentType(ContentType.JSON)
        .body(pharmacyChainRq)
        .when()
        .post("/v1/pharmacy-chain/save")
        .then()
        .assertThat()
        .statusCode(200);
    assertEquals(1, pharmacyChainRepository.countByShortName(
        savedPharmacyChain.getShortName()));
  }

  @Test
  @SneakyThrows
  void getAllTest() {
    pharmacyChainRepository.save(
        pharmacyChainMapper.fromDtoToEntity(pharmacyChainRq, getUserInfoBody()));
    var response = given()
        .when()
        .get("/v1/pharmacy-chain/get-all")
        .then()
        .assertThat()
        .statusCode(200)
        .extract()
        .as(PharmacyChainRs[].class);
    assertThat(response).hasSize(1);
    assertEquals(response[0].getShortName(), pharmacyChainRq.getShortName());
    assertEquals(response[0].getAddress(), pharmacyChainRq.getAddress());
    assertEquals(response[0].getLocale(), pharmacyChainRq.getLocale());
    assertEquals(response[0].getJuridicalForm(), pharmacyChainRq.getJuridicalForm());
    assertEquals(response[0].getJuridicalName(), pharmacyChainRq.getJuridicalName());
    assertEquals(response[0].getInn(), pharmacyChainRq.getInn());
  }

}
