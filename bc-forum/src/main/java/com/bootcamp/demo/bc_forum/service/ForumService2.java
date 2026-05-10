package com.bootcamp.demo.bc_forum.service;

import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.bootcamp.demo.bc_forum.model.CommentDto;
import com.bootcamp.demo.bc_forum.model.PostDto;
import com.bootcamp.demo.bc_forum.model.UserDto2;

@Service
public class ForumService2 {

  public List<UserDto2> getUsers(){
    RestTemplate restTemplate= new RestTemplate();
    String url = "https://jsonplaceholder.typicode.com/users";
    UserDto2 [] userDto2 = restTemplate.getForObject(url, UserDto2 [].class);
    return Arrays.asList(userDto2);
  }

  public List<PostDto> getpost(){
    RestTemplate restTemplate = new RestTemplate();
    String url= "https://jsonplaceholder.typicode.com/posts";
    PostDto[] postdto = restTemplate.getForObject(url, PostDto [].class);
    return Arrays.asList(postdto);

  }

  public List<CommentDto> getcomment(){
    RestTemplate restTemplate = new RestTemplate();
    String url = "https://jsonplaceholder.typicode.com/comments";
    CommentDto[] commentDtos = restTemplate.getForObject(url, CommentDto[].class);
    return Arrays.asList(commentDtos);

  }


}
