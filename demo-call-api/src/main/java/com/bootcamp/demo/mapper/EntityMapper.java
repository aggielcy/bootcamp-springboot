package com.bootcamp.demo.mapper;

import org.springframework.stereotype.Component;
import com.bootcamp.demo.demo_call_api.entity.AddressEntity;
import com.bootcamp.demo.demo_call_api.entity.UserEntity;
import com.bootcamp.demo.demo_call_api.model.UserDto;

@Component
public class EntityMapper {
  
  public UserEntity map(UserDto userDto){
    return UserEntity.builder()//
          .name(userDto.getName()) //
          .username(userDto.getUsername()) //
          .email(userDto.getEmail()) //
          .phone(userDto.getPhone()) //
          .website(userDto.getWebsite()) //
          .build();
  }

  public AddressEntity map(UserDto.Address userDto){
    return AddressEntity.builder() //
          .street(userDto.getStreet()) //
          .suite(userDto.getSuite()) //
          .city(userDto.getCity()) //
          .zipcode(userDto.getZipcode()) //
          .lat(userDto.getGeo().getLat()) //
          .lng(userDto.getGeo().getLng()) //
          .build();
  }


  
  
}
