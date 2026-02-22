package com.vladislav.mapper;

import com.vladislav.dto.request.PharmacyChainRq;
import com.vladislav.dto.response.PharmacyChainRs;
import com.vladislav.entity.PharmacyChain;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = "spring")
public interface PharmacyChainMapper {

  PharmacyChain fromDtoToEntity(PharmacyChainRq pharmacyChainRq);
  PharmacyChainRs fromEntityToDto(PharmacyChain pharmacyChain);

}
