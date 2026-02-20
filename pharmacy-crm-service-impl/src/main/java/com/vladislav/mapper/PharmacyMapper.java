package com.vladislav.mapper;

import com.vladislav.dto.request.PharmacyRq;
import com.vladislav.dto.response.PharmacyRs;
import com.vladislav.entity.Pharmacy;
import com.vladislav.entity.PharmacyChain;
import org.springframework.stereotype.Component;

@Component
public class PharmacyMapper {

  public Pharmacy dtoToEntity(PharmacyRq pharmacyRq, PharmacyChain pharmacyChain) {
    Pharmacy pharmacy = new Pharmacy();
    pharmacy.setAddress(pharmacyRq.getAddress());
    pharmacy.setName(pharmacyRq.getName());
    pharmacy.setInn(pharmacyRq.getInn());
    pharmacy.setCategory(pharmacyRq.getCategory());
    pharmacy.setJuridicalForm(pharmacyRq.getJuridicalForm());
    pharmacy.setPharmacyChain(pharmacyChain);
    return pharmacy;
  }

  public PharmacyRs entityToDto(Pharmacy pharmacy) {
    PharmacyRs pharmacyRs = new PharmacyRs();
    pharmacyRs.setAddress(pharmacy.getAddress());
    pharmacyRs.setName(pharmacy.getName());
    pharmacyRs.setInn(pharmacy.getInn());
    pharmacyRs.setCategory(pharmacy.getCategory());
    pharmacyRs.setJuridicalForm(pharmacy.getJuridicalForm());
    pharmacyRs.setPharmacyChainId(pharmacy.getPharmacyChain().getId());
    return pharmacyRs;

  }

}
