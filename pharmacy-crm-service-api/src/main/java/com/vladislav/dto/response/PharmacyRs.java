package com.vladislav.dto.response;

import java.util.UUID;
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
public class PharmacyRs {

  private String address;

  private String name;

  private Long inn;

  private String category;

  private String juridicalForm;

  private UUID pharmacyChainId;

}
