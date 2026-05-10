package com.bootcamp.demo.demo_helloworld;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;



@Controller
@ResponseBody
public class HelloworldController {

  //! API (application Prodgamming Interface)
  //http://localhost:8080/hello
  @GetMapping(value = "/hello") 
  public String sayHello(){
    return "hello world";
  }


  //! API (application Prodgamming Interface)
  //http://localhost:8080/bye
  @GetMapping(value = "/bye")
    public String sayBye(){
    return "GoodBye";
  }

  //Parameter
  //URL design
  //1. Path Variable http://localhost:8080/person/name/John/age/18
  //2. Request Paratmeter http://localhost:8080/person?name=John&age=18

@GetMapping(value = "/person/name/{name}/age/{age}")
 public String createperson1(@PathVariable String name, @PathVariable int age) {
     return name +"-"+age;
 }
 

  @GetMapping(value= "/person")
  public String createPerson2(@RequestParam String name, @RequestParam int age){
    return name + "-" + age;
  }


  }
  


  

