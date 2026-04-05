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
  public class UpdatedPharmacyRq {

    @NotBlank(message = "Address can't be null")
    private String address;

    @NotBlank(message = "Name can't be null")
    private String name;

    @NotNull(message = "Inn can't be null")
    private Long inn;

    @NotBlank(message = "Category can't be null")
    private String category;

    @NotBlank(message = "Juridical form can't be null")
    private String juridicalForm;

  }
