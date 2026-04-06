package com.vladislav.controller;


import static com.vladislav.IntegrationMocks.mockGetToken;
import static com.vladislav.IntegrationMocks.mockGetUserInfo;
import static com.vladislav.TestData.getPharmacyChainRqBody;
import static com.vladislav.TestData.getPharmacyRqBody;
import static com.vladislav.TestData.getUserInfoBody;
import static com.vladislav.constants.MessageConstant.PHARMACY_CHAIN_NOT_FOUND_MESSAGE;
import static com.vladislav.constants.MessageConstant.PHARMACY_NOT_FOUND_MESSAGE;
import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.vladislav.dto.request.UpdatedPharmacyRq;
import com.vladislav.dto.response.PharmacyRs;
import com.vladislav.entity.Pharmacy;
import com.vladislav.entity.PharmacyChain;
import com.vladislav.mapper.PharmacyChainMapper;
import com.vladislav.mapper.PharmacyMapper;
import com.vladislav.repository.PharmacyChainRepository;
import com.vladislav.repository.PharmacyRepository;
import io.restassured.http.ContentType;
import java.util.UUID;
import lombok.SneakyThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

class PharmacyControllerTest extends AbstractIntegrationControllerTest {

  @Autowired
  private PharmacyChainRepository pharmacyChainRepository;

  @Autowired
  private PharmacyChainMapper pharmacyChainMapper;

  @Autowired
  private PharmacyRepository pharmacyRepository;

  @Autowired
  private PharmacyMapper pharmacyMapper;

  @BeforeEach
  @SneakyThrows
  void setUp() {
    pharmacyChainRepository.deleteAll();
    pharmacyRepository.deleteAll();
  }

  @SneakyThrows
  private PharmacyChain savePharmacyChain() {
    return pharmacyChainRepository.save(
        pharmacyChainMapper.fromDtoToEntity(getPharmacyChainRqBody(), getUserInfoBody()));
  }

  @SneakyThrows
  private Pharmacy savePharmacy(PharmacyChain pharmacyChain) {
    var pharmacyRq = getPharmacyRqBody();
    pharmacyRq.setPharmacyChainId(pharmacyChain.getId());
    return pharmacyRepository.save(
        pharmacyMapper.fromDtoToEntity(pharmacyRq, pharmacyChain, getUserInfoBody()));
  }

  @Test
  @SneakyThrows
  @DisplayName("Успешное сохранение аптеки")
  void saveTest() {
    var savedPharmacyChain = savePharmacyChain();
    var pharmacyRq = getPharmacyRqBody();
    pharmacyRq.setPharmacyChainId(savedPharmacyChain.getId());
    mockGetToken();
    mockGetUserInfo();
    var response = given()
        .header("Content-Type", "customHeader")
        .contentType(ContentType.JSON)
        .body(pharmacyRq)
        .when()
        .post("/v1/pharmacy/save")
        .then()
        .statusCode(200)
        .extract()
        .as(PharmacyRs.class);
    var saved = pharmacyRepository.findByInn(response.getInn());
    assertThat(saved).isPresent();
    var existingPharmacy = saved.get();
    assertEquals(pharmacyRq.getAddress(), existingPharmacy.getAddress());
    assertEquals(pharmacyRq.getCategory(), existingPharmacy.getCategory());
    assertEquals(pharmacyRq.getName(), existingPharmacy.getName());
    assertEquals(pharmacyRq.getJuridicalForm(), existingPharmacy.getJuridicalForm());
    assertEquals(pharmacyRq.getInn(), existingPharmacy.getInn());
    assertEquals(pharmacyRq.getPharmacyChainId(), existingPharmacy.getPharmacyChain().getId());

    assertEquals(pharmacyRq.getAddress(), response.getAddress());
    assertEquals(pharmacyRq.getCategory(), response.getCategory());
    assertEquals(pharmacyRq.getName(), response.getName());
    assertEquals(pharmacyRq.getJuridicalForm(), response.getJuridicalForm());
    assertEquals(pharmacyRq.getInn(), response.getInn());
    assertEquals(pharmacyRq.getPharmacyChainId(), response.getPharmacyChainId());
  }

  @Test
  @SneakyThrows
  @DisplayName("Сохранение аптеки когда id аптечной сети не найден")
  void saveWhenPharmacyChainIsNotFoundTest() {
    var pharmacyRq = getPharmacyRqBody();
    pharmacyRq.setPharmacyChainId(UUID.randomUUID());
    var exceptionMessage = given()
        .header("Content-Type", "customHeader")
        .contentType(ContentType.JSON)
        .body(pharmacyRq)
        .when()
        .post("/v1/pharmacy/save")
        .then()
        .statusCode(400)
        .extract()
        .asString();
    assertEquals(String.format(PHARMACY_CHAIN_NOT_FOUND_MESSAGE, pharmacyRq.getPharmacyChainId()), exceptionMessage);
  }

  @Test
  @DisplayName("Получение аптеки по id")
  void getByIdTest() {
    var savedPharmacy = savePharmacy(savePharmacyChain());
    var response = given()
        .when()
        .get("/v1/pharmacy/get/{id}", savedPharmacy.getId())
        .then()
        .statusCode(200)
        .extract()
        .as(PharmacyRs.class);
    assertEquals(savedPharmacy.getName(), response.getName());
    assertEquals(savedPharmacy.getInn(), response.getInn());
    assertEquals(savedPharmacy.getPharmacyChain().getId(), response.getPharmacyChainId());
    assertEquals(savedPharmacy.getAddress(), response.getAddress());
    assertEquals(savedPharmacy.getCategory(), response.getCategory());
    assertEquals(savedPharmacy.getJuridicalForm(), response.getJuridicalForm());
  }

  @Test
  @DisplayName("Получение аптеки по id, когда id не найден ")
  void getByIdWhenNotFoundTest() {
    var randomId = UUID.randomUUID();
    var exceptionMessage = given()
        .when()
        .get("/v1/pharmacy/get/{id}", randomId)
        .then()
        .statusCode(400)
        .extract()
        .asString();
    assertEquals(String.format(PHARMACY_NOT_FOUND_MESSAGE, randomId), exceptionMessage);
  }

  @Test
  @DisplayName("Обновление существующей аптеки")
  void updateTest() {
    var savedPharmacy = savePharmacy(savePharmacyChain());

    var updatedPharmacyRq = new UpdatedPharmacyRq("New address", "New name", savedPharmacy.getInn(),
        "b", "OAO");

    var response = given()
        .contentType(ContentType.JSON)
        .body(updatedPharmacyRq)
        .when()
        .put("/v1/pharmacy/update/{id}", savedPharmacy.getId())
        .then()
        .statusCode(200)
        .extract()
        .as(PharmacyRs.class);

    assertEquals(updatedPharmacyRq.getAddress(), response.getAddress());
    assertEquals(updatedPharmacyRq.getName(), response.getName());
    assertEquals(updatedPharmacyRq.getCategory(), response.getCategory());
    assertEquals(updatedPharmacyRq.getJuridicalForm(), response.getJuridicalForm());

  }

  @Test
  @DisplayName("Обновление существующей аптеки, когда она не найдена")
  void updateWhenNotFoundTest() {
    var randomId = UUID.randomUUID();
    var updatedPharmacyRq = new UpdatedPharmacyRq("New address", "New name", 2523523L,
        "b", "OAO");
    var exceptionMessage = given()
        .contentType(ContentType.JSON)
        .body(updatedPharmacyRq)
        .when()
        .put("/v1/pharmacy/update/{id}", randomId)
        .then()
        .statusCode(400)
        .extract()
        .asString();
    assertEquals(String.format(PHARMACY_NOT_FOUND_MESSAGE, randomId), exceptionMessage);
  }

  @Test
  @DisplayName("Успешное удаление аптеки")
  void deleteTest() {
    var savedPharmacy = savePharmacy(savePharmacyChain());
    given()
        .when()
        .delete("/v1/pharmacy/delete/{id}", savedPharmacy.getId())
        .then()
        .statusCode(200);
    assertTrue(pharmacyRepository.findById(savedPharmacy.getId()).isEmpty());
  }

  @Test
  @DisplayName("Удаление аптеки когда она не найдена")
  void deleteWhenNotFoundTest() {
    var randomId = UUID.randomUUID();
    var exceptionMessage = given()
        .when()
        .delete("/v1/pharmacy/delete/{id}", randomId)
        .then()
        .statusCode(400)
        .extract()
        .asString();
    assertEquals(String.format(PHARMACY_NOT_FOUND_MESSAGE, randomId), exceptionMessage);
  }

  @Test
  @DisplayName("Получение списка аптек по id аптечной сети")
  void getByChainIdTest() {

    var savedPharmacy = savePharmacy(savePharmacyChain());

    var listPharmacyRs = given()
        .when()
        .get("v1/pharmacy/get-pharmacy-by-chain/{id}", savedPharmacy.getPharmacyChain().getId())
        .then()
        .statusCode(200)
        .extract()
        .as(PharmacyRs[].class);
    assertThat(listPharmacyRs).hasSize(1);
    assertEquals(savedPharmacy.getName(), listPharmacyRs[0].getName());
    assertEquals(savedPharmacy.getJuridicalForm(), listPharmacyRs[0].getJuridicalForm());
    assertEquals(savedPharmacy.getAddress(), listPharmacyRs[0].getAddress());
    assertEquals(savedPharmacy.getCategory(), listPharmacyRs[0].getCategory());
    assertEquals(savedPharmacy.getPharmacyChain().getId(), listPharmacyRs[0].getPharmacyChainId());
    assertEquals(savedPharmacy.getInn(), listPharmacyRs[0].getInn());


  }

  @Test
  @DisplayName("Получение списка аптек по id аптечной сети, когда id не найден")
  void findByChainIdWhenNotFoundTest() {
    var randomId = UUID.randomUUID();
    var exceptionMessage = given()
        .when()
        .get("/v1/pharmacy/get-pharmacy-by-chain/{id}", randomId)
        .then()
        .statusCode(400)
        .extract()
        .asString();
    assertEquals(String.format(PHARMACY_CHAIN_NOT_FOUND_MESSAGE, randomId), exceptionMessage);
  }
}
