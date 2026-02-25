package com.vladislav.controller;

import com.vladislav.dto.request.PharmacyChainRq;
import com.vladislav.dto.response.PharmacyChainRs;
import com.vladislav.service.PharmacyChainService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PharmacyChainControllerImpl implements PharmacyChainController {

  private final PharmacyChainService pharmacyChainService;


  @Override
  public List<PharmacyChainRs> getAll() {
    return pharmacyChainService.findAll();
  }

  @Override
  public PharmacyChainRs save(PharmacyChainRq pharmacyChainRq) {
    return pharmacyChainService.save(pharmacyChainRq);
  }
}
