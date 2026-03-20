package com.vladislav.mapper;

import com.vladislav.dto.request.PharmacyChainRq;
import com.vladislav.dto.response.PharmacyChainRs;
import com.vladislav.dto.response.UserInfoRs;
import com.vladislav.entity.PharmacyChain;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = "spring")
public interface PharmacyChainMapper {
  @Mapping(target = "id", ignore = true)
  @Mapping(target = "auditInfo.createdBy", source = "userInfoRs.userName")
  @Mapping(target = "auditInfo.updatedBy", source = "userInfoRs.userName")
  PharmacyChain fromDtoToEntity(PharmacyChainRq pharmacyChainRq, UserInfoRs userInfoRs);
  PharmacyChainRs fromEntityToDto(PharmacyChain pharmacyChain);
  List<PharmacyChainRs> fromEntityListToDtoList(List<PharmacyChain> pharmacyChainList);

}
