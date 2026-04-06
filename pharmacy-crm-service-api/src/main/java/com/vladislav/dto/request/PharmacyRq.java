package com.vladislav.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PharmacyRq {

  @NotBlank(message = "Address can't be null")
  private String address;

  @NotBlank(message = "Name can't be null")
  private String name;

  @NotNull(message = "INN can't be null")
  private Long inn;

  @NotBlank(message = "Category can't be null")
  private String category;

  @NotBlank(message = "Juridical form can't be null")
  private String juridicalForm;

  @NotNull(message = "Pharmacy chain ID can't be null")
  private UUID pharmacyChainId;

}
