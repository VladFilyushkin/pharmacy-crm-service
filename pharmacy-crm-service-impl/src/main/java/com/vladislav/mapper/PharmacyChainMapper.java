package com.vladislav.mapper;

import com.vladislav.dto.request.PharmacyChainRq;
import com.vladislav.dto.response.PharmacyChainRs;
import com.vladislav.entity.PharmacyChain;
import org.springframework.stereotype.Component;

@Component
public class PharmacyChainMapper {

  public PharmacyChain dtoToEntity(PharmacyChainRq pharmacyChainRq) {
    PharmacyChain pharmacyChain = new PharmacyChain();
    pharmacyChain.setAddress(pharmacyChainRq.getAddress());
    pharmacyChain.setLocale(pharmacyChainRq.getLocale());
    pharmacyChain.setShortName(pharmacyChainRq.getShortName());
    pharmacyChain.setJuridicalName(pharmacyChainRq.getJuridicalName());
    pharmacyChain.setJuridicalForm(pharmacyChainRq.getJuridicalForm());
    return pharmacyChain;
  }

  public PharmacyChainRs entityToDto(PharmacyChain pharmacyChain) {
    PharmacyChainRs pharmacyChainRs = new PharmacyChainRs();
    pharmacyChainRs.setAddress(pharmacyChain.getAddress());
    pharmacyChainRs.setLocale(pharmacyChain.getLocale());
    pharmacyChainRs.setShortName(pharmacyChain.getShortName());
    pharmacyChainRs.setJuridicalName(pharmacyChain.getJuridicalName());
    pharmacyChain.setJuridicalForm(pharmacyChain.getJuridicalForm());
    return pharmacyChainRs;
  }

}
