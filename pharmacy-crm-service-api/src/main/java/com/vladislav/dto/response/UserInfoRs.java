package com.vladislav.dto.response;

import java.time.LocalDate;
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
public class UserInfoRs {

  private UUID id;

  private String userName;

  private LocalDate birthDate;

}
