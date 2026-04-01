package com.vladislav;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vladislav.dto.request.PharmacyChainRq;
import com.vladislav.dto.request.PharmacyRq;
import java.io.IOException;

public class TestData {

  public static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
  private static final String CREATE_PHARMACY_RQ_BODY = "bodyRq/save-pharmacy-chain.json";
  private static final String CREATE_PHARMACY_BODY = "bodyRq/save-pharmacy.json";

  public static <T> T deserialize(String path, Class<T> clazz) throws IOException {
    return OBJECT_MAPPER.readValue(TestData.class.getClassLoader().getResource(path), clazz);
  }

  public static PharmacyChainRq getPharmacyChainRqBody() throws IOException {
    return deserialize(CREATE_PHARMACY_RQ_BODY, PharmacyChainRq.class);
  }

  public static PharmacyRq getPharmacyRqBody() throws IOException {
    return deserialize(CREATE_PHARMACY_BODY, PharmacyRq.class);
  }

}
