package com.bootcamp.demo.demo_calculator;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@ResponseBody
public class Calculator {

 // http://localhost:8080/addmethod?a=1&b=2
  @GetMapping(value= "/addmethod")
  public Integer getAddResult(@RequestParam Integer a, @RequestParam Integer b) {
    return  (a + b)  ;
  }
  
  @GetMapping(value= "/sum/{x}/{y}")
  public Integer sum(@RequestAttribute (value ="y") Integer salary
  , @RequestAttribute (value ="x") Integer bonus) {
    return salary + bonus ;
  }
  
  @GetMapping(value= "/sum/{x}/{y}")
  public String sum2(@RequestAttribute String x, @RequestAttribute String y){
    try{
      return "" + Integer.valueOf(x) + Integer.valueOf(y);
    } catch (NumberFormatException e){
      return "Invalid Value";
    }
  }
  

  
}
