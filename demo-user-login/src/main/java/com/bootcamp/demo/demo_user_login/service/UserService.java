package com.bootcamp.demo.demo_user_login.service;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bootcamp.demo.demo_user_login.dto.LoginResponse;
import com.bootcamp.demo.demo_user_login.dto.RegisterRequest;
import com.bootcamp.demo.demo_user_login.entity.UserEntity;
import com.bootcamp.demo.demo_user_login.exception.BusinessException;
import com.bootcamp.demo.demo_user_login.exception.SysError;
import com.bootcamp.demo.demo_user_login.repository.UserRepository;

@Service
public class UserService {
  @Autowired
  private UserRepository userRepository;


  public LoginResponse login(String username, String password) {
    Optional<UserEntity> oUserEntity =
        this.userRepository.findByUsername(username);
    SysError sysError = null;
    if (oUserEntity.isPresent()) {
      UserEntity userEntity = oUserEntity.get();
      if (!password.equals(userEntity.getPassword())) {
         sysError = SysError.INVALID_PASSWORD;
      }
    } else {
      sysError = SysError.USERNAME_NOT_FOUND;
    }
    return LoginResponse.builder() //
        .message(sysError.getMessage()) //
        .code(sysError.getCode()) //
        .build(); //
  }

  public UserEntity register(RegisterRequest registerRequest) {
    if (existsByUsername(registerRequest.getUsername()))
      throw BusinessException.of(SysError.USERNAME_NOT_FOUND); // error
    if (!isValidPassword(registerRequest.getPassword()))
      throw BusinessException.of(SysError.PASSWORD_INVALID_FORMAT); // error
    return this.register(registerRequest.getUsername(),
        registerRequest.getPassword());
  }

  public Optional<UserEntity> findByUsername(String username) {
    return this.userRepository.findByUsername(username);
  }

  private boolean existsByUsername(String username) {
    return this.userRepository.existsByUsername(username);
  }

  private boolean isValidPassword(String password) {
    return password.length() >= 8;
  }

  private UserEntity register(String username, String password) {
    UserEntity userEntity = UserEntity.builder() //
        .username(username) //
        .password(password) //
        .build();
    return this.userRepository.save(userEntity);
  }
}