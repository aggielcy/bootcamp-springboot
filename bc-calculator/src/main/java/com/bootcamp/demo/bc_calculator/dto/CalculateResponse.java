package com.bootcamp.demo.bc_calculator.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CalculateResponse {
  private String x;
  private String y;
  private String operation;
  private String result;
}
