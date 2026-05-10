package com.bootcamp.demo.demo_call_api.mapper;

import org.springframework.stereotype.Component;
import com.bootcamp.demo.demo_call_api.entity.AddressEntity;
import com.bootcamp.demo.demo_call_api.entity.CompanyEntity;
import com.bootcamp.demo.demo_call_api.entity.GeoEntity;
import com.bootcamp.demo.demo_call_api.entity.UserEntity;
import com.bootcamp.demo.demo_call_api.model.UserDto;

@Component
public class EntityMapper {
  public UserEntity map(UserDto dto) {
    return UserEntity.builder() //
        .username(dto.getUsername()) //
        .name(dto.getName()) //
        .email(dto.getEmail()) //
        .phone(dto.getPhone()) //
        .website(dto.getWebsite()) //
        .build();
  }

  public AddressEntity map(UserDto.AddressDto dto) {
    return AddressEntity.builder() //
        .street(dto.getStreet()) //
        .suite(dto.getSuite()) //
        .city(dto.getCity()) //
        .zipcode(dto.getZipcode()) //
        .build();
  }

  public GeoEntity map(UserDto.AddressDto.GeoDto dto) {
    return GeoEntity.builder() //
        .latitude(Double.valueOf(dto.getLat())) //
        .longitude(Double.valueOf(dto.getLng())) //
        .build();
  }

  public CompanyEntity map(UserDto.CompanyDto dto) {
    return CompanyEntity.builder() //
        .name(dto.getName()) //
        .catchPhrase(dto.getCatchPhrase()) //
        .bs(dto.getBs()) //
        .build();
  }
}