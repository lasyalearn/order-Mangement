package com.orderapp.service;

import com.orderapp.dao.OrderDao;
import com.orderapp.dto.InventoryDto;
import com.orderapp.dto.OrderDto;
import com.orderapp.dto.ProductDto;
import com.orderapp.entites.Order;
import com.orderapp.exception.ExceedsAvailableQuantityException;
import com.orderapp.exception.InventoryNotFoundException;
import com.orderapp.exception.OrderNotFoundException;
import com.orderapp.exception.ProductNotFoundException;
import com.orderapp.utils.conversion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService
{
    @Autowired
    private KafkaTemplate<Object, OrderDto> kafkaTemplate;

    private final OrderDao orderDao;
    private final InventoryProxyService inventoryProxyService;
    private final ProductProxyService productProxyService;

    @Autowired
    public OrderServiceImpl(OrderDao orderDao, InventoryProxyService inventoryProxyService, ProductProxyService productProxyService) {
        this.orderDao = orderDao;
        this.inventoryProxyService = inventoryProxyService;
        this.productProxyService = productProxyService;
    }

    @Override
    public OrderDto placeOrder(OrderDto orderDto) {
        try {
            System.out.println(orderDto.getProductCode());
            InventoryDto inventoryDto = inventoryProxyService.getInventoryByProductCode(orderDto.getProductCode());

            if (inventoryDto.getQuantity() < orderDto.getQuantity()) {
                throw new ExceedsAvailableQuantityException("Exceeded the available quantity");
            }

            inventoryProxyService.subtractQuantityFromInventory(orderDto.getProductCode(), orderDto.getQuantity());
            ProductDto productDto = productProxyService.getProductByProductCode(orderDto.getProductCode());

            orderDto.setProductName(productDto.getName());
            orderDto.setPrice(productDto.getPrice());
            orderDto.setTotalPrice(productDto.getPrice().multiply(BigDecimal.valueOf(orderDto.getQuantity())));
            orderDto.setOrderStatus("Placed");

            Order order = orderDao.save(conversion.toOrder(orderDto));
            kafkaTemplate.send("order-notification-topic",conversion.toOrderDto(order));

            return conversion.toOrderDto(order);
        } catch (ProductNotFoundException e) {
            throw new ProductNotFoundException("Product not found: " + orderDto.getProductCode());
        }catch (InventoryNotFoundException e) {
            throw new InventoryNotFoundException("Inventory not found for product: " + orderDto.getProductCode());
        } catch (Exception e) {
            throw new InventoryNotFoundException("Inventory not found for product: " + orderDto.getProductCode());
        }
    }

    @Override
    public OrderDto getOrderById(int orderId) {
        Order order = orderDao.findByOrderId(orderId);
        if (order == null) {
            throw new OrderNotFoundException("Order with ID " + orderId + " not found.");
        }
        return conversion.toOrderDto(order);
    }

    @Override
    public OrderDto cancelOrder(int orderId) {
        Order order = orderDao.findByOrderId(orderId);
        if (order == null) {
            throw new OrderNotFoundException("Order with ID " + orderId + " not found.");
        }

        order.setOrderStatus("Cancelled");
        inventoryProxyService.addQuantityToInventory(order.getProductCode(), order.getQuantity());
        kafkaTemplate.send("order-notification-topic",conversion.toOrderDto(order));

        orderDao.delete(order);

        return conversion.toOrderDto(order);
    }

    @Override
    public OrderDto updateOrder(OrderDto orderDto) {
        Order existingOrder = orderDao.findByOrderId(orderDto.getOrderId());
        if (existingOrder == null) {
            throw new OrderNotFoundException("Order with ID " + orderDto.getOrderId() + " not found.");
        }

        int currentQuantity = existingOrder.getQuantity();
        int newQuantity = orderDto.getQuantity();
        int changeInQuantity;

        InventoryDto inventoryDto = inventoryProxyService.getInventoryByProductCode(orderDto.getProductCode());
        if (inventoryDto == null) {
            throw new InventoryNotFoundException("Inventory not found for product: " + orderDto.getProductCode());
        }

        if (currentQuantity > newQuantity) {
            changeInQuantity = currentQuantity - newQuantity;
            inventoryProxyService.addQuantityToInventory(orderDto.getProductCode(), changeInQuantity);
        } else if (currentQuantity < newQuantity) {
            changeInQuantity = newQuantity - currentQuantity;
            if (inventoryDto.getQuantity() < changeInQuantity) {
                throw new ExceedsAvailableQuantityException("Not enough stock available!");
            }
            inventoryProxyService.subtractQuantityFromInventory(orderDto.getProductCode(), changeInQuantity);
        }

        existingOrder.setQuantity(newQuantity);
        existingOrder.setTotalPrice(orderDto.getTotalPrice().multiply(BigDecimal.valueOf(newQuantity)));
        existingOrder.setOrderStatus("Updated");

        Order updatedOrder = orderDao.save(existingOrder);
        kafkaTemplate.send("order-notification-topic",conversion.toOrderDto(updatedOrder));

        return conversion.toOrderDto(updatedOrder);
    }

    @Override
    public List<OrderDto> getAllOrders() {
        List<Order> orders = orderDao.findAll();
        if (orders.isEmpty()) {
            throw new OrderNotFoundException("No orders found.");
        }
        return orders.stream().map(conversion::toOrderDto).toList();
    }
}
