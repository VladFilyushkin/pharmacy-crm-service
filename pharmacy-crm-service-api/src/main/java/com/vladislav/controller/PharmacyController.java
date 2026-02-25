package com.vladislav.controller;

import com.vladislav.dto.request.PharmacyRq;
import com.vladislav.dto.request.UpdatedPharmacyRq;
import com.vladislav.dto.response.PharmacyRs;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/v1/pharmacy")
public interface PharmacyController {

  @PostMapping("/save")
  PharmacyRs save(@RequestBody @Valid PharmacyRq pharmacyRq);

  @GetMapping("/get/{id}")
  PharmacyRs getById(@PathVariable("id") UUID pharmacyId);

  @PutMapping("/update/{id}")
  PharmacyRs update(@PathVariable("id") UUID pharmacyId,
      @Valid @RequestBody UpdatedPharmacyRq updatedPharmacyRq);

  @DeleteMapping("/delete/{id}")
  void delete(@PathVariable("id") UUID pharmacyId);

  @GetMapping("/get-pharmacy-by-chain/{pharmacyChainId}")
  List<PharmacyRs> getPharmacyByChain(@PathVariable("pharmacyChainId") UUID chainId);



}
