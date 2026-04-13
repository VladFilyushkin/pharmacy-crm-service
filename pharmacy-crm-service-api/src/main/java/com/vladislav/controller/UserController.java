package com.vladislav.controller;


import com.vladislav.dto.UpdateTokenRq;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("v1/user")
public interface UserController {

  @GetMapping("/get-token/{inn}")
  String getToken(@PathVariable Long inn);
  @PatchMapping("/update-token")
  String updateToken(@RequestBody @Valid UpdateTokenRq updateTokenRq);

}
