package com.bootcamp.demo.bc_calculator.dto;

import com.bootcamp.demo.bc_calculator.model.Operation;
import lombok.Getter;
import lombok.Setter;

@Getter
public class MathRequest {
  private String x;
  private String y;
  private Operation method;
  @Setter
  private String result;
  

}
