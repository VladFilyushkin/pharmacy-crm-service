package com.vladislav.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PharmacyChainRq {

  @NotBlank(message = "Address can't be null")
  private String address;

  @NotNull(message = "Locale can't be null")
  private Boolean locale;

  @NotNull(message = "INN can't be null")
  private Long inn;

  @NotBlank(message = "Short name can't be null")
  private String shortName;

  @NotBlank(message = "Juridical name can't be null")
  private String juridicalName;

  @NotBlank(message = "Juridical form can't be null")
  private String juridicalForm;

  private String region;

}
