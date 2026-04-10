package com.vladislav.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("v1/user")
public interface UserController {

  @GetMapping("/get-token/{inn}")
  String getToken(@PathVariable Long inn);

}
