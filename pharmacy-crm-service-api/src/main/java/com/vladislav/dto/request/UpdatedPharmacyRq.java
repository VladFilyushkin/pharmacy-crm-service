package com.vladislav.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdatedPharmacyRq {

  private String address;

  private String name;

  private Long inn;

  private String category;

  private String juridicalForm;

}
