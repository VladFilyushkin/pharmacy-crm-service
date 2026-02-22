package com.vladislav.controller;

import com.vladislav.dto.request.PharmacyChainRq;
import com.vladislav.dto.response.PharmacyChainRs;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping( "/v1/pharmacy-chain")
public interface PharmacyChainController {

  @GetMapping("/get-all")
  List<PharmacyChainRq> getAll();

  @PostMapping("/save")
  PharmacyChainRs save(@RequestBody @Valid PharmacyChainRq pharmacyChainRq);





}
