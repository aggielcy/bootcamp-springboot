package com.bootcamp.demo.demo_call_api.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.bootcamp.demo.demo_call_api.entity.AddressEntity;
import com.bootcamp.demo.demo_call_api.entity.CompanyEntity;
import com.bootcamp.demo.demo_call_api.entity.GeoEntity;
import com.bootcamp.demo.demo_call_api.entity.UserEntity;
import com.bootcamp.demo.demo_call_api.mapper.EntityMapper;
import com.bootcamp.demo.demo_call_api.model.UserDto;
import com.bootcamp.demo.demo_call_api.repository.AddressRepository;
import com.bootcamp.demo.demo_call_api.repository.CompanyRepository;
import com.bootcamp.demo.demo_call_api.repository.GeoRepository;
import com.bootcamp.demo.demo_call_api.repository.UserRepository;

@Service
public class ForumService {
  @Autowired
  private UserRepository userRepository;
  @Autowired
  private AddressRepository addressRepository;
  @Autowired
  private CompanyRepository companyRepository;
  @Autowired
  private GeoRepository geoRepository;
  @Autowired
  private EntityMapper entityMapper;

  public List<UserDto> getUsers() {
    RestTemplate restTemplate = new RestTemplate();
    String url = "https://jsonplaceholder.typicode.com/users";
    // ! Deserialization (反序列化) - List = Array (json -> [])
    // Json String -> Java Object (List or Object)
    UserDto[] userDtos = restTemplate.getForObject(url, UserDto[].class); // RestFul GET
    return Arrays.asList(userDtos);
  }

  public List<UserEntity> getUsersFromDB() {
    return this.userRepository.findAll();
  }

  // database
  public List<UserEntity> insertUsers() {
    RestTemplate restTemplate = new RestTemplate();
    String url = "https://jsonplaceholder.typicode.com/users";
    UserDto[] userDtos = restTemplate.getForObject(url, UserDto[].class);
    // Clear First
    this.geoRepository.deleteAll();
    this.addressRepository.deleteAll();
    this.companyRepository.deleteAll();
    this.userRepository.deleteAll();

    // array of dto -> list of entity
    List<UserEntity> userEntities = new ArrayList<>();
    for (UserDto dto : userDtos) {
      UserEntity userEntity = this.entityMapper.map(dto);

      AddressEntity addressEntity = this.entityMapper.map(dto.getAddressDto());
      addressEntity.setUserEntity(userEntity);

      GeoEntity geoEntity =
          this.entityMapper.map(dto.getAddressDto().getGeoDto());
      geoEntity.setAddressEntity(addressEntity);

      CompanyEntity companyEntity = this.entityMapper.map(dto.getCompanyDto());
      companyEntity.setUserEntity(userEntity);

      // Insert Into Database
      this.userRepository.save(userEntity);
      this.addressRepository.save(addressEntity);
      this.companyRepository.save(companyEntity);
      this.geoRepository.save(geoEntity);
      userEntities.add(userEntity);
    }
    return userEntities;
  }

}