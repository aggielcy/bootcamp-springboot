package com.bootcamp.demo.bc_forum.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import com.bootcamp.demo.bc_forum.Dto.ForumUserDto2;
import com.bootcamp.demo.bc_forum.model.UserDto2;
import com.bootcamp.demo.bc_forum.service.ForumService2;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
public class ForumController2 {
  @Autowired
  private ForumService2 forumService2;


  //option 1 writing (beginner level)
  @GetMapping(value = "/users3")
  public List<ForumUserDto2> getUser() {
    List<ForumUserDto2> forumUserDto2s = new ArrayList<>();
    List<UserDto2> userDto2s = this.forumService2.getUsers();
    for (UserDto2 userDto2 : userDto2s) {
      ForumUserDto2 forumUserDto2 = ForumUserDto2.builder()//
          .email(userDto2.getEmail())//
          .phone(userDto2.getPhone())//
          .username(userDto2.getUsername())//
          .build();//
      forumUserDto2s.add(forumUserDto2);
    }
    return forumUserDto2s;

  }

 //option 2 writing (intermediate level)
   @GetMapping(value = "/users4")
  public List<ForumUserDto2> getUser1() {
    return this.forumService2.getUsers().stream() //
    .map( e -> {
      return ForumUserDto2.builder()//
      .email(e.getEmail()) //
      .phone(e.getPhone()) //
      .username(e.getUsername())//
      .build();
    }).collect(Collectors.toList());

  
    
  }
  


  }



