package com.bootcamp.demo.demo_user_login.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class RegisterResponse {
  private String code;
  private String message; // "Success." "Username already exists" "Invalid Password Pattern."
}