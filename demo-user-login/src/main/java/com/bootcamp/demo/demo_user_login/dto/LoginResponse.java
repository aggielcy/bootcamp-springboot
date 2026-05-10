package com.bootcamp.demo.demo_user_login.dto;

import lombok.Builder;
import lombok.Getter;

// ! API response -> LoginResult

@Getter
@Builder
public class LoginResponse {
  private String code;
  private String message; 
  // enum
  // "Success." "Username Not Found." "Wrong Password."
}