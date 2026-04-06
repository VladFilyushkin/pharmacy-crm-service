package com.vladislav.controller;

import static com.vladislav.IntegrationMocks.mockGetToken;
import static com.vladislav.IntegrationMocks.mockGetUserInfo;
import static com.vladislav.TestData.getPharmacyChainRqBody;
import static com.vladislav.TestData.getUserInfoBody;
import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.vladislav.dto.response.PharmacyChainRs;
import com.vladislav.mapper.PharmacyChainMapper;
import com.vladislav.repository.PharmacyChainRepository;
import io.restassured.http.ContentType;
import lombok.SneakyThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

class PharmacyChainControllerTest extends AbstractIntegrationControllerTest {

  @Autowired
  private PharmacyChainRepository pharmacyChainRepository;
  @Autowired
  private PharmacyChainMapper pharmacyChainMapper;

  @BeforeEach
  @SneakyThrows
  void setUp() {
    pharmacyChainRepository.deleteAll();
  }

  @Test
  @SneakyThrows
  @DisplayName("Успешное сохранение аптечной сети")
  void saveTest() {
    mockGetToken();
    mockGetUserInfo();
    var rq = getPharmacyChainRqBody();
    var response = given()
        .header("Content-Type", "customHeader")
        .contentType(ContentType.JSON)
        .body(rq)
        .when()
        .post("/v1/pharmacy-chain/save")
        .then()
        .assertThat()
        .statusCode(200)
        .extract()
        .as(PharmacyChainRs.class);
    var saved = pharmacyChainRepository.findByShortName(response.getShortName());
    assertThat(saved).isPresent();
    var existingPharmacyChain = saved.get();
    assertEquals(rq.getInn(), existingPharmacyChain.getInn());
    assertEquals(rq.getShortName(), existingPharmacyChain.getShortName());
    assertEquals(rq.getAddress(), existingPharmacyChain.getAddress());
    assertEquals(rq.getLocale(), existingPharmacyChain.getLocale());
    assertEquals(rq.getJuridicalForm(), existingPharmacyChain.getJuridicalForm());
    assertEquals(rq.getJuridicalName(), existingPharmacyChain.getJuridicalName());

    assertEquals(rq.getInn(), response.getInn());
    assertEquals(rq.getShortName(), response.getShortName());
    assertEquals(rq.getAddress(), response.getAddress());
    assertEquals(rq.getLocale(), response.getLocale());
    assertEquals(rq.getJuridicalForm(), response.getJuridicalForm());
    assertEquals(rq.getJuridicalName(), response.getJuridicalName());
  }

  @Test
  @SneakyThrows
  @DisplayName("Сохранение апетчной сети, когда сеть с таким  Short Name уже существует")
  void saveWhenShortNameAlreadyExistsTest() {
    var rq = getPharmacyChainRqBody();
    var savedPharmacyChain = pharmacyChainRepository.save(
        pharmacyChainMapper.fromDtoToEntity(rq, getUserInfoBody()));
    given()
        .header("Content-Type", "customHeader")
        .contentType(ContentType.JSON)
        .body(rq)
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
  @DisplayName("Получение списка всех аптечных сетей")
  void getAllTest() {
    var rq = getPharmacyChainRqBody();
    pharmacyChainRepository.save(
        pharmacyChainMapper.fromDtoToEntity(rq, getUserInfoBody()));
    var response = given()
        .when()
        .get("/v1/pharmacy-chain/get-all")
        .then()
        .assertThat()
        .statusCode(200)
        .extract()
        .as(PharmacyChainRs[].class);
    assertThat(response).hasSize(1);
    assertEquals(rq.getShortName(), response[0].getShortName());
    assertEquals(rq.getAddress(), response[0].getAddress());
    assertEquals(rq.getLocale(), response[0].getLocale());
    assertEquals(rq.getJuridicalForm(), response[0].getJuridicalForm());
    assertEquals(rq.getJuridicalName(), response[0].getJuridicalName());
    assertEquals(rq.getInn(), response[0].getInn());
  }

}
