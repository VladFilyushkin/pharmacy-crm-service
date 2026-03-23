package com.vladislav.service;

import com.vladislav.dto.response.UserInfoRs;

public interface UserService {

  String getUserToken(Long inn);
  UserInfoRs getUserInfo(String token);

}
