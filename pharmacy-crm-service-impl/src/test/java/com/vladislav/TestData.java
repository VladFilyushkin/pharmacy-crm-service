package com.vladislav;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.vladislav.dto.request.PharmacyChainRq;
import com.vladislav.dto.request.PharmacyRq;
import com.vladislav.dto.request.UpdatedPharmacyRq;
import com.vladislav.dto.response.PharmacyChainRs;
import com.vladislav.dto.response.PharmacyRs;
import com.vladislav.dto.response.UserInfoRs;
import com.vladislav.entity.Pharmacy;
import com.vladislav.entity.PharmacyChain;
import java.io.IOException;
import java.time.LocalDate;

public class TestData {

  public static final ObjectMapper OBJECT_MAPPER = new ObjectMapper().registerModule(
      new JavaTimeModule());
  private static final String CREATE_PHARMACY_RQ_BODY = "bodyRq/save-pharmacy-chain.json";
  private static final String CREATE_PHARMACY_BODY = "bodyRq/save-pharmacy.json";
  public static final String GET_USER_INFO_BODY = "bodyRq/user-info.json";

  public static <T> T deserialize(String path, Class<T> clazz) throws IOException {
    return OBJECT_MAPPER.readValue(TestData.class.getClassLoader().getResource(path), clazz);
  }

  public static PharmacyChainRq getPharmacyChainRqBody() throws IOException {
    return deserialize(CREATE_PHARMACY_RQ_BODY, PharmacyChainRq.class);
  }

  public static PharmacyRq getPharmacyRqBody() throws IOException {
    return deserialize(CREATE_PHARMACY_BODY, PharmacyRq.class);
  }

  public static UserInfoRs getUserInfoBody() throws IOException {
    return deserialize(GET_USER_INFO_BODY, UserInfoRs.class);
  }

  public static PharmacyChainRq getPharmacyChainRqForUnit() {
    return PharmacyChainRq.builder()
        .address("test address")
        .locale(true)
        .inn(1234567L)
        .shortName("short name test")
        .juridicalName("juridical name test")
        .juridicalForm("juridical form test")
        .build();
  }

  public static PharmacyChainRs getPharmacyChainRsForUnit() {
    return PharmacyChainRs.builder()
        .address("test address")
        .locale(true)
        .inn(1234567L)
        .shortName("short name test")
        .juridicalName("juridical name test")
        .juridicalForm("juridical form test")
        .build();
  }

  public static PharmacyChain getPharmacyChainForUnit() {
    return PharmacyChain.builder()
        .address("test address")
        .locale(true)
        .inn(1234567L)
        .shortName("short name test")
        .juridicalName("juridical name test")
        .juridicalForm("juridical form test")
        .build();
  }

  public static PharmacyRq getPharmacyRqForUnit() {
    return PharmacyRq.builder()
        .inn(1255231512L)
        .address("Test address")
        .name("Test name")
        .category("A")
        .juridicalForm("OOO")
        .build();
  }

  public static PharmacyRs getPharmacyRsForUnit() {
    return PharmacyRs.builder()
        .inn(1255231512L)
        .address("Test address")
        .name("Test name")
        .category("A")
        .juridicalForm("OOO")
        .build();
  }

  public static Pharmacy getPharmacyForUnit() {
    return Pharmacy.builder()
        .inn(1255231512L)
        .address("Test address")
        .name("Test name")
        .category("A")
        .juridicalForm("OOO")
        .build();
  }

  public static UpdatedPharmacyRq getUpdatedPharmacyRqForUnit() {
    return UpdatedPharmacyRq.builder()
        .address("updated test address")
        .name("updated test name")
        .inn(1255231512L)
        .category("B")
        .juridicalForm("OAO")
        .build();
  }

  public static UserInfoRs getUserInfoRsForUnit() {
    return UserInfoRs.builder()
        .userName("Ben Laden")
        .birthDate(LocalDate.of(2001, 11, 9))
        .build();
  }

}
