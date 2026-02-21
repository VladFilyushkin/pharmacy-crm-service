package com.vladislav.mapper;

import com.vladislav.dto.request.PharmacyRq;
import com.vladislav.dto.response.PharmacyRs;
import com.vladislav.entity.Pharmacy;
import com.vladislav.entity.PharmacyChain;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = "spring")
public interface PharmacyMapper {
  @Mapping(target = "id", ignore = true)
  @Mapping(source = "pharmacyRq.address", target = "address")
  @Mapping(source = "pharmacyRq.name", target = "name")
  @Mapping(source = "pharmacyRq.inn", target = "inn")
  @Mapping(source = "pharmacyRq.category", target = "category")
  @Mapping(source = "pharmacyRq.juridicalForm", target = "juridicalForm")
  @Mapping(source = "pharmacyChain", target = "pharmacyChain")
  Pharmacy fromDtoToEntity(PharmacyRq pharmacyRq, PharmacyChain pharmacyChain);

  @Mapping(source = "pharmacyChain.id", target = "pharmacyChainId")
  PharmacyRs fromEntityToDto(Pharmacy pharmacy);

}
