package com.bootcamp.demo.demo_call_api.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import com.bootcamp.demo.demo_call_api.dto.ForumUserDto;
import com.bootcamp.demo.demo_call_api.entity.UserEntity;
import com.bootcamp.demo.demo_call_api.mapper.DtoMapper;
import com.bootcamp.demo.demo_call_api.model.UserDto;
import com.bootcamp.demo.demo_call_api.service.ForumService;

@RestController
public class ForumController {
  @Autowired
  private ForumService forumService;
  @Autowired
  private DtoMapper dtoMapper;

  @GetMapping(value = "/users")
  public List<ForumUserDto> getUsers() {
    // List<Apple> -> List<Banana>
    List<ForumUserDto> forumUserDtos = new ArrayList<>();
    List<UserDto> userDtos = this.forumService.getUsers();
    for (UserDto userDto : userDtos) {
      ForumUserDto forumUserDto = this.dtoMapper.map(userDto);
      forumUserDtos.add(forumUserDto);
    }
    return forumUserDtos;

    // return this.forumService.getUsers().stream() //
    // .map(e -> {
    // return ForumUserDto.builder() //
    // .email(e.getEmail()) //
    // .phone(e.getPhone()) //
    // .username(e.getUsername()) //
    // .build();
    // }).collect(Collectors.toList());
  }

  // Post to DB
  @PostMapping(value = "/users")
  public List<UserEntity> storeUsers() {
    return this.forumService.insertUsers();
  }

  // Get from DB
  @GetMapping(value = "/db/users")
  public List<ForumUserDto> getUsersFromDB() {
    return this.forumService.getUsersFromDB().stream() //
        .map(e -> this.dtoMapper.map(e)) // Stream<UserEntity> -> Stream<ForumUserDto>
        .collect(Collectors.toList());
  }


}