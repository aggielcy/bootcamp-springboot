package com.bootcamp.demo.demo_call_api.mapper;

import org.springframework.stereotype.Component;
import com.bootcamp.demo.demo_call_api.dto.ForumUserDto;
import com.bootcamp.demo.demo_call_api.entity.UserEntity;
import com.bootcamp.demo.demo_call_api.model.UserDto;

@Component
public class DtoMapper {
  // Method Signature: method name + input params
  public ForumUserDto map(UserEntity userEntity) {
    return ForumUserDto.builder() //
        .email(userEntity.getEmail()) //
        .phone(userEntity.getPhone()) //
        .username(userEntity.getUsername()) //
        .build();
  }

  public ForumUserDto map(UserDto userDto) {
    return ForumUserDto.builder() //
        .email(userDto.getEmail()) //
        .phone(userDto.getPhone()) //
        .username(userDto.getUsername()) //
        .build();
  }
}