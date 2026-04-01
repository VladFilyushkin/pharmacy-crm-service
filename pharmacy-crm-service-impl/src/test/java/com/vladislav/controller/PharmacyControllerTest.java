package com.vladislav.controller;


import static com.vladislav.IntegrationMocks.mockGetToken;
import static com.vladislav.IntegrationMocks.mockGetUserInfo;
import static com.vladislav.TestData.getPharmacyChainRqBody;
import static com.vladislav.TestData.getPharmacyRqBody;
import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

import com.vladislav.dto.request.PharmacyRq;
import com.vladislav.dto.request.UpdatedPharmacyRq;
import com.vladislav.dto.response.PharmacyChainRs;
import com.vladislav.dto.response.PharmacyRs;
import com.vladislav.repository.PharmacyChainRepository;
import com.vladislav.repository.PharmacyRepository;
import io.restassured.http.ContentType;
import java.util.UUID;
import lombok.SneakyThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

class PharmacyControllerTest extends AbstractIntegrationControllerTest {

  @Autowired
  private PharmacyChainRepository pharmacyChainRepository;

  @Autowired
  private PharmacyRepository pharmacyRepository;

  private PharmacyRq pharmacyRq;

  @BeforeEach
  @SneakyThrows
  void setUp() {
    pharmacyChainRepository.deleteAll();
    pharmacyRepository.deleteAll();
    mockGetToken();
    mockGetUserInfo();
    var pharmacyChainRs = given()
        .header("Content-Type", "customHeader")
        .contentType(ContentType.JSON)
        .body(getPharmacyChainRqBody())
        .when()
        .post("/v1/pharmacy-chain/save")
        .then()
        .statusCode(200)
        .extract()
        .as(PharmacyChainRs.class);
    var pharmacyChainId = pharmacyChainRepository.findByShortName(pharmacyChainRs.getShortName())
        .get().getId();
    pharmacyRq = getPharmacyRqBody();
    pharmacyRq.setPharmacyChainId(pharmacyChainId);
  }

  @Test
  @SneakyThrows
  void saveTest() {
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
    assertThat(saved.get().getAddress()).isEqualTo(pharmacyRq.getAddress());
    assertThat(saved.get().getCategory()).isEqualTo(pharmacyRq.getCategory());
    assertThat(saved.get().getName()).isEqualTo(pharmacyRq.getName());
    assertThat(saved.get().getJuridicalForm()).isEqualTo(pharmacyRq.getJuridicalForm());
    assertThat(saved.get().getInn()).isEqualTo(pharmacyRq.getInn());
    assertThat(saved.get().getPharmacyChain().getId()).isEqualTo(pharmacyRq.getPharmacyChainId());
  }

  @Test
  void saveWhenPharmacyChainIsNotFoundTest() {
    pharmacyRq.setPharmacyChainId(UUID.randomUUID());
    given()
        .header("Content-Type", "customHeader")
        .contentType(ContentType.JSON)
        .body(pharmacyRq)
        .when()
        .post("/v1/pharmacy/save")
        .then()
        .statusCode(400);
  }

  @Test
  void getByIdTest() {
    given()
        .contentType(ContentType.JSON)
        .body(pharmacyRq)
        .when()
        .post("/v1/pharmacy/save")
        .then()
        .statusCode(200);
    UUID savedId = pharmacyRepository.findByInn(pharmacyRq.getInn()).get().getId();
    var response = given()
        .when()
        .get("/v1/pharmacy/get/{id}", savedId)
        .then()
        .statusCode(200)
        .extract()
        .as(PharmacyRs.class);
    assertThat(response.getName()).isEqualTo(pharmacyRq.getName());
    assertThat(response.getInn()).isEqualTo(pharmacyRq.getInn());
  }

  @Test
  void getByIdWhenNotFoundTest() {
    given()
        .when()
        .get("/v1/pharmacy/get/{id}", UUID.randomUUID())
        .then()
        .statusCode(400);
  }

  @Test
  void updateTest() {
    given()
        .header("Content-Type", "customHeader")
        .contentType(ContentType.JSON)
        .body(pharmacyRq)
        .when()
        .post("/v1/pharmacy/save")
        .then()
        .statusCode(200);
    var id = pharmacyRepository.findByInn(pharmacyRq.getInn()).get().getId();
    var updatedPharmacyRq = new UpdatedPharmacyRq("New address", "New name", pharmacyRq.getInn(),
        "b", "OAO");
    given()
        .contentType(ContentType.JSON)
        .body(updatedPharmacyRq)
        .when()
        .put("/v1/pharmacy/update/{id}", id)
        .then()
        .statusCode(200);
    var updated = pharmacyRepository.findByInn(pharmacyRq.getInn());
    assertThat(updated.get().getAddress()).isEqualTo(updatedPharmacyRq.getAddress());
    assertThat(updated.get().getName()).isEqualTo(updatedPharmacyRq.getName());
  }

  @Test
  void updateWhenNotFoundTest() {
    var updatedPharmacyRq = new UpdatedPharmacyRq("New address", "New name", pharmacyRq.getInn(),
        "b", "OAO");
    given()
        .contentType(ContentType.JSON)
        .body(updatedPharmacyRq)
        .when()
        .put("/v1/pharmacy/update/{id}", UUID.randomUUID())
        .then()
        .statusCode(400);
  }

  @Test
  void deleteTest() {
    given()
        .header("Content-Type", "customHeader")
        .contentType(ContentType.JSON)
        .body(pharmacyRq)
        .when()
        .post("/v1/pharmacy/save")
        .then()
        .statusCode(200);
    var id = pharmacyRepository.findByInn(pharmacyRq.getInn()).get().getId();
    given()
        .when()
        .delete("/v1/pharmacy/delete/{id}", id)
        .then()
        .statusCode(200);
    assertThat(pharmacyRepository.findByInn(pharmacyRq.getInn())).isEmpty();
  }

  @Test
  void deleteWhenNotFoundTest() {
    given()
        .when()
        .delete("/v1/pharmacy/delete/{id}", UUID.randomUUID())
        .then()
        .statusCode(400);
  }

  @Test
  void getByChainIdTest() {
    given()
        .header("Content-Type", "customHeader")
        .contentType(ContentType.JSON)
        .body(pharmacyRq)
        .when()
        .post("/v1/pharmacy/save")
        .then()
        .statusCode(200);
    var listPharmacyRs = given()
        .when()
        .get("v1/pharmacy/get-pharmacy-by-chain/{id}", pharmacyRq.getPharmacyChainId())
        .then()
        .statusCode(200)
        .extract()
        .as(PharmacyRs[].class);
    assertThat(listPharmacyRs).hasSize(1);
    assertThat(listPharmacyRs[0].getName()).isEqualTo(pharmacyRq.getName());
    assertThat(listPharmacyRs[0].getInn()).isEqualTo(pharmacyRq.getInn());
  }

  @Test
  void findByChainIdWhenNotFoundTest() {
    given()
        .when()
        .get("/v1/pharmacy/get-pharmacy-by-chain/{id}", UUID.randomUUID())
        .then()
        .statusCode(400);
  }

}
