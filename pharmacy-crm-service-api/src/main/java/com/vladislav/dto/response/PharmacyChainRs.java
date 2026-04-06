package com.vladislav.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PharmacyChainRs {

  private String address;

  private Boolean locale;

  private Long inn;

  private String shortName;

  private String juridicalName;

  private String juridicalForm;

  private String region;

}
