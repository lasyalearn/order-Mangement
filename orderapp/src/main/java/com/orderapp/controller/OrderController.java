package com.orderapp.controller;

import com.orderapp.dto.ErrorDetails;
import com.orderapp.dto.OrderDto;
import com.orderapp.exception.ExceedsAvailableQuantityException;
import com.orderapp.exception.InventoryNotFoundException;
import com.orderapp.exception.OrderNotFoundException;
import com.orderapp.exception.ProductNotFoundException;
import com.orderapp.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orderApi")
public class OrderController
{
    private OrderService orderService;
    @Autowired
    public OrderController(OrderService orderService)
    {
        this.orderService = orderService;
    }
    //    public OrderDto placeOrder(OrderDto orderDto);
    @PostMapping("/order")
    public ResponseEntity<?> placeOrder(@Valid @RequestBody OrderDto orderDto)
    {
        try {
            return ResponseEntity.ok(orderService.placeOrder(orderDto));
        }catch (ProductNotFoundException e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorDetails("Product not found: " + e.getMessage(), HttpStatus.NOT_FOUND.value()));
        }catch (InventoryNotFoundException e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorDetails("Inventory not found: " + e.getMessage(), HttpStatus.NOT_FOUND.value()));
        }catch (ExceedsAvailableQuantityException e)
        {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorDetails("Exceeded the available quantity: " + e.getMessage(), HttpStatus.BAD_REQUEST.value()));
        }
        catch (Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorDetails("Error placing order: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value()));
        }
    }
    //    public OrderDto getOrderById(int orderId);
    @GetMapping("/order/{orderId}")
    public ResponseEntity<?> getOrderById(@PathVariable int orderId)
    {
        try {
            return ResponseEntity.ok(orderService.getOrderById(orderId));
        } catch (OrderNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorDetails("Order not found: " + e.getMessage(), HttpStatus.NOT_FOUND.value()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorDetails("Error retrieving order: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value()));
        }
    }
    //    public OrderDto cancelOrder(int orderId);
    @DeleteMapping("/order/{orderId}")
    public ResponseEntity<?> cancelOrder(@PathVariable int orderId)
    {
        try {
            return ResponseEntity.ok(orderService.cancelOrder(orderId));
        }catch (OrderNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorDetails("Order not found: " + e.getMessage(), HttpStatus.NOT_FOUND.value()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorDetails("Error canceling order: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value()));
        }
    }
    //    public OrderDto updateOrder(OrderDto orderDto);
    @PutMapping("/order")
    public ResponseEntity<?> updateOrder(@Valid@RequestBody OrderDto orderDto)
    {
        try {
            return ResponseEntity.ok(orderService.updateOrder(orderDto));
        }catch (OrderNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorDetails("Order not found: " + e.getMessage(), HttpStatus.NOT_FOUND.value()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorDetails("Error updating order: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value()));
        }
    }
    //    public List<OrderDto> getAllOrders();
    @GetMapping("/orders")
    public ResponseEntity<?> getAllOrders()
    {
        try {
            return ResponseEntity.ok(orderService.getAllOrders());
        }catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorDetails("Empty order list: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value()));
        }
    }
}