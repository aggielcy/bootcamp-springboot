package com.bootcamp.demo.demo_restful_api;

//import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

//@AllArgsConstructor
@Getter
public class Name {
  private static long idCounter = 0;


  @Setter
  private Long id;   //only this attribute has set

  private String firstName;
  private String lastName;

    public Name(String firstName, String lastName){  //becoz no one will use id to constructor, so take out allagruconstructor
    this.firstName = firstName;
    this.lastName = lastName;
    this.id = ++idCounter;
  }
  
}
