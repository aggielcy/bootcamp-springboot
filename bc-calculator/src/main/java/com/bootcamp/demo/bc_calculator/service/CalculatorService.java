package com.bootcamp.demo.bc_calculator.service;


import java.math.BigDecimal;
import java.math.RoundingMode;
import org.springframework.stereotype.Service;
import com.bootcamp.demo.bc_calculator.dto.MathRequest;
import com.bootcamp.demo.bc_calculator.model.Operation;

@Service
public class CalculatorService {

  // enum + switch
  public double operate(Operation operation, double x, double y, int scale,
      RoundingMode roundingMode) {
    if (scale < 0)
      throw new IllegalArgumentException("Scale >= 0.");
    return switch (operation) {
      case ADD -> BigDecimal.valueOf(x).add(BigDecimal.valueOf(y))
          .setScale(scale).doubleValue();
      case SUB -> BigDecimal.valueOf(x).subtract(BigDecimal.valueOf(y))
          .setScale(scale).doubleValue();
      case MUL -> BigDecimal.valueOf(x).multiply(BigDecimal.valueOf(y))
          .setScale(scale).doubleValue();
      case DIV -> BigDecimal.valueOf(x)
          .divide(BigDecimal.valueOf(y), scale, roundingMode).doubleValue();
    };
  }

  public String getResult2(MathRequest mathRequest) {


    BigDecimal x = new BigDecimal(mathRequest.getX());
    BigDecimal y = new BigDecimal(mathRequest.getY());

    switch (mathRequest.getMethod()) {
      case ADD:
        mathRequest.setResult(x.add(y).toString());
        return mathRequest.getResult();
      case SUB:
        mathRequest.setResult(x.subtract(y).toString());
        return mathRequest.getResult();
      case MUL:
        mathRequest.setResult(x.multiply(y).toString());
        return mathRequest.getResult();
      case DIV:
        mathRequest.setResult(x.divide(y, 5, RoundingMode.HALF_UP).toString());
        return mathRequest.getResult();
      default:
        return "";
    }
  }



}
