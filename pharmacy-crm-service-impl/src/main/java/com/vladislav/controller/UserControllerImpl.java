package com.vladislav.controller;

import com.vladislav.dto.UpdateTokenRq;
import com.vladislav.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserControllerImpl implements UserController {

  private final UserService userService;

  @Override
  public String getToken(Long inn) {
    return userService.getTokenByInn(inn);
  }

  @Override
  public String updateToken(UpdateTokenRq updateTokenRq) {
    return userService.updateToken(updateTokenRq);
  }

}
