package com.vladislav.mapper;

import com.vladislav.entity.Pharmacy;
import com.vladislav.entity.PharmacyChain;
import com.vladislav.entity.PharmacyToken;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = "spring")
public interface PharmacyTokenMapper {
  @Mapping(target = "inn",source = "pharmacy.inn")
  @Mapping(target = "token", source = "token")
  @Mapping(target = "expiredDate", expression = "java(java.time.LocalDate.now().plusDays(1))")
  PharmacyToken fromStringToEntity(String token, Pharmacy pharmacy);

  @Mapping(target = "inn", source = "pharmacyChain.inn")
  @Mapping(target = "token", source = "token")
  @Mapping(target = "expiredDate", expression = "java(java.time.LocalDate.now().plusDays(1))")
  PharmacyToken fromStringToEntity(String token, PharmacyChain pharmacyChain);
}


