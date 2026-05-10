package com.bootcamp.demo.demo_user_login.controller;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import com.bootcamp.demo.demo_user_login.dto.LoginResponse;
import com.bootcamp.demo.demo_user_login.dto.RegisterRequest;
import com.bootcamp.demo.demo_user_login.dto.RegisterResponse;
import com.bootcamp.demo.demo_user_login.entity.UserEntity;
import com.bootcamp.demo.demo_user_login.exception.BusinessException;
import com.bootcamp.demo.demo_user_login.exception.SysError;
import com.bootcamp.demo.demo_user_login.service.UserService;

@Controller
@ResponseBody
public class UserController {
  @Autowired
  private UserService userService;

  @GetMapping(value = "/user")
  public UserEntity getUser(@RequestParam String username) {
    Optional<UserEntity> oUserEntity =
        this.userService.findByUsername(username);
    return oUserEntity.isPresent() ? oUserEntity.get() : null;
  }

  @PostMapping(value = "/register")
  public RegisterResponse register(
      @RequestBody RegisterRequest registerRequest) {
    try {
      this.userService.register(registerRequest);
      return RegisterResponse.builder() //
          .code(SysError.SUCCESS.getCode())
          .message(SysError.SUCCESS.getMessage()) //
          .build();
    } catch (BusinessException e) {
      return RegisterResponse.builder() //
          .code(e.getCode()) //
          .message(e.getMessage()) //
          .build();
    }
  }

  // @RequestBody -> for PostMapping, PutMapping ONLY
  // @RequestParam/@PathVariable -> for post, delete, put, get
  @GetMapping(value = "/login")
  public LoginResponse login(@RequestParam String username,
      @RequestParam String password) {
    return this.userService.login(username, password);
  }
}