package com.bootcamp.demo.demo_jpa_database.service;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bootcamp.demo.demo_jpa_database.entity.OrderEntity;
import com.bootcamp.demo.demo_jpa_database.entity.OrderItemEntity;
import com.bootcamp.demo.demo_jpa_database.repository.CartItemRepository;
import com.bootcamp.demo.demo_jpa_database.repository.ItemRepository;
import com.bootcamp.demo.demo_jpa_database.repository.OrderRepository;

@Service
public class OrderService {

  @Autowired
  private OrderRepository orderRepository;
  @Autowired
  private ItemRepository itemRepository;
  @Autowired
  private CartItemRepository cartItemRepository;

  public OrderEntity checkout(List<OrderItemEntity> orderItemEntities) {

     //Place Order
    Double orderAmount = orderItemEntities.stream() //
        .mapToDouble(item -> item.getPrice() * item.getQuantity()) // DoubleStream
        .sum();
    OrderEntity orderEntity = OrderEntity.builder() //
        .amount(orderAmount)
        .orderTime(LocalDateTime.now()) //
        .build();
    for (OrderItemEntity orderItem : orderItemEntities) {
      orderItem.setOrderEntity(orderEntity);
      orderItem.setSubtotal(orderItem.getPrice()*orderItem.getQuantity());
    }
    this.orderRepository.save(orderEntity); // one insert
    this.itemRepository.saveAll(orderItemEntities); // many insert 
    
    // Clear Cart
    this.cartItemRepository.deleteAll();

    return orderEntity;
  }
}
