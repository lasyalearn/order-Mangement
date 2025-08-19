package com.orderapp.utils;

import com.orderapp.dto.OrderDto;
import com.orderapp.entites.Order;

public class conversion {
    public static OrderDto toOrderDto(Order order) {
        OrderDto orderDto = new OrderDto();
        orderDto.setOrderId(order.getOrderId());
        orderDto.setOrderStatus(order.getOrderStatus());
        orderDto.setProductCode(order.getProductCode());
        orderDto.setQuantity(order.getQuantity());
        orderDto.setPrice(order.getPrice());
        orderDto.setCustomerEmail(order.getCustomerEmail());
        orderDto.setTotalPrice(order.getTotalPrice());
        orderDto.setProductName(order.getProductName());
        return orderDto;
    }
    public static Order toOrder(OrderDto orderDto) {
        Order order = new Order();
        order.setOrderId(orderDto.getOrderId());
        order.setOrderStatus(orderDto.getOrderStatus());
        order.setProductCode(orderDto.getProductCode());
        order.setPrice(orderDto.getPrice());
        order.setTotalPrice(orderDto.getTotalPrice());
        order.setQuantity(orderDto.getQuantity());
        order.setCustomerEmail(orderDto.getCustomerEmail());
        order.setProductName(orderDto.getProductName());
        return order;
    }
}
