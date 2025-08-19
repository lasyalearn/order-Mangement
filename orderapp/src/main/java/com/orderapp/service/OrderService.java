package com.orderapp.service;

import com.orderapp.dto.OrderDto;

import java.math.BigDecimal;
import java.util.List;

public interface OrderService
{
    public OrderDto placeOrder(OrderDto orderDto);
    public OrderDto getOrderById(int orderId);
    public OrderDto cancelOrder(int orderId);
    public OrderDto updateOrder(OrderDto orderDto);
    public List<OrderDto> getAllOrders();
}
