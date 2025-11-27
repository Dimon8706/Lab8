package com.example.projects.Service;

import com.example.projects.Dto.OrderDto;

import java.util.List;

public interface OrderService {

    List<OrderDto> getOrders();
    OrderDto getOrder(String id);
    OrderDto addOrder(OrderDto orderDto);
    OrderDto updateOrder(String id, OrderDto orderDto);
    boolean deleteOrder(String id);
}