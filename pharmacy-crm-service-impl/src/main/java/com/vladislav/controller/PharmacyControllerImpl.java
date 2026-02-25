package com.vladislav.controller;

import com.vladislav.dto.request.PharmacyRq;
import com.vladislav.dto.request.UpdatedPharmacyRq;
import com.vladislav.dto.response.PharmacyRs;
import com.vladislav.service.PharmacyService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PharmacyControllerImpl implements PharmacyController {

  private final PharmacyService pharmacyService;

  @Override
  public PharmacyRs save(PharmacyRq pharmacyRq) {
    return pharmacyService.save(pharmacyRq);
  }

  @Override
  public PharmacyRs getById(UUID pharmacyId) {
    return pharmacyService.findById(pharmacyId);
  }

  @Override
  public PharmacyRs update(UUID pharmacyId, UpdatedPharmacyRq updatedPharmacyRq) {
    return pharmacyService.update(pharmacyId, updatedPharmacyRq);
  }

  @Override
  public void delete(UUID pharmacyId) {
    pharmacyService.delete(pharmacyId);
  }

  @Override
  public List<PharmacyRs> getPharmacyByChain(UUID chainId) {
    return pharmacyService.findByPharmacyChainId(chainId);
  }
}
