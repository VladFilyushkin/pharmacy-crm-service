package com.vladislav.mapper;

import com.vladislav.dto.request.PharmacyRq;
import com.vladislav.dto.request.UpdatedPharmacyRq;
import com.vladislav.dto.response.PharmacyRs;
import com.vladislav.entity.Pharmacy;
import com.vladislav.entity.PharmacyChain;
import com.vladislav.entity.PharmacyToken;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = "spring")
public interface PharmacyMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "address", source = "pharmacyRq.address")
  @Mapping(target = "name", source = "pharmacyRq.name")
  @Mapping(target = "inn", source = "pharmacyRq.inn")
  @Mapping(target = "category", source = "pharmacyRq.category")
  @Mapping(target = "juridicalForm", source = "pharmacyRq.juridicalForm")
  @Mapping(target = "pharmacyChain", source = "pharmacyChain")
  Pharmacy fromDtoToEntity(PharmacyRq pharmacyRq, PharmacyChain pharmacyChain);

  @Mapping(target = "pharmacyChainId", source = "pharmacyChain.id")
  PharmacyRs fromEntityToDto(Pharmacy pharmacy);

  @Mapping(target = "id", ignore = true)
  void updatePharmacyFromDto(UpdatedPharmacyRq rq, @MappingTarget Pharmacy pharmacy);

  List<PharmacyRs> fromEntityListToDtoList(List<Pharmacy> pharmacyList);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "token", source = "token")
  @Mapping(target = "expiredDate", expression = "java(java.time.LocalDate.now().plusDays(1))")
  @Mapping(target = "pharmacy", source = "pharmacy")
  PharmacyToken fromEntityToPharmacyToken(Pharmacy pharmacy, String token);

}
