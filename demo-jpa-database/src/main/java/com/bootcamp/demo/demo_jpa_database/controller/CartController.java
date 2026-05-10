package com.bootcamp.demo.demo_jpa_database.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import com.bootcamp.demo.demo_jpa_database.entity.CartItemEntity;
import com.bootcamp.demo.demo_jpa_database.service.CartService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@Controller
@ResponseBody
public class CartController {
  @Autowired
  private CartService cartService;

  //place 
  @PostMapping (value="/cartItem")
  public CartItemEntity create (@RequestBody CartItemEntity cartItemEntity){
    return this.cartService.place(cartItemEntity);
  }

  //remove
  @DeleteMapping (value = "/removeItem")
  public void delete(@PathVariable Long id){
     this.cartService.remove(id);
  }

  //clear all items
  @DeleteMapping(value ="/removeall")
  public void removeall(){
    this.cartService.removeAll();
  }


  //get all items
  @GetMapping(value = "/getItem")
  public List<CartItemEntity> get() {
      return this.cartService.getAll();
  }
  
  
}
