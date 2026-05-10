package com.bootcamp.demo.mapper;

import org.springframework.stereotype.Component;
import com.bootcamp.demo.demo_call_api.dto.ForumUserDto;
import com.bootcamp.demo.demo_call_api.entity.UserEntity;

@Component
public class DtoMapper {
  public ForumUserDto map(UserEntity userEntity){
    return ForumUserDto.builder() //
   .email(userEntity.getEmail()) //
    .phone(userEntity.getPhone()) //
   .username(userEntity.getUsername()) //
    .build();

  }


  public ForumUserDto map(UserDto userDto){
    return ForumUserDto.builder() //
   .email(userDto.getEmail()) //
    .phone(userDto.getPhone()) //
   .username(userDto.getUsername()) //
    .build();

  }


}
