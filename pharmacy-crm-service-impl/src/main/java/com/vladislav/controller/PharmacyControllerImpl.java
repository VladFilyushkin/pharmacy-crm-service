package com.vladislav.controller;

import com.vladislav.dto.request.PharmacyRq;
import com.vladislav.dto.request.UpdatedPharmacyRq;
import com.vladislav.dto.response.PharmacyRs;
import com.vladislav.service.PharmacyService;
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
    return null;
  }

  @Override
  public PharmacyRs update(UUID pharmacyId, UpdatedPharmacyRq updatedPharmacyRq) {
    return null;
  }

  @Override

  public void delete(UUID pharmacyId) {
  //TODO: реализовать в рамках задачи 4
  }

  @Override
  public PharmacyRs getPharmacyByChain(UUID chainId) {
    return null;
  }
}
