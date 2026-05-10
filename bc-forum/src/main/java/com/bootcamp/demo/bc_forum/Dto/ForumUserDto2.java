package com.bootcamp.demo.bc_forum.Dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ForumUserDto2 {
  private String email;
  private String phone;
  private String username;
  
}
