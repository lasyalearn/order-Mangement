package com.orderapp.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.orderapp.dto.OrderDto;
import com.orderapp.exception.InventoryNotFoundException;
import com.orderapp.exception.OrderNotFoundException;
import com.orderapp.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class OrderControllerTest {

    private MockMvc mockMvc;

    @Mock
    private OrderService orderService;

    @InjectMocks
    private OrderController orderController;

    private OrderDto orderDto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(orderController).build();

        orderDto = new OrderDto();
        orderDto.setOrderId(1);
        orderDto.setProductCode("P123");
        orderDto.setQuantity(2);
        orderDto.setCustomerEmail("test@example.com");
    }

    @Test
    void testPlaceOrder_Success() throws Exception {
        when(orderService.placeOrder(any(OrderDto.class))).thenReturn(orderDto);

        mockMvc.perform(post("/orderApi/order")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(orderDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.orderId").value(1))
                .andExpect(jsonPath("$.productCode").value("P123"));
    }

    @Test
    void testPlaceOrder_InventoryNotFound() throws Exception {
        when(orderService.placeOrder(any(OrderDto.class)))
                .thenThrow(new InventoryNotFoundException("Inventory not found for product P123"));

        mockMvc.perform(post("/orderApi/order")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(orderDto)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Inventory not found: Inventory not found for product P123"));
    }

    @Test
    void testGetOrderById_Success() throws Exception {
        when(orderService.getOrderById(1)).thenReturn(orderDto);

        mockMvc.perform(get("/orderApi/order/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.orderId").value(1));
    }

    @Test
    void testGetOrderById_NotFound() throws Exception {
        when(orderService.getOrderById(1)).thenThrow(new OrderNotFoundException("Order ID 1 not found"));

        mockMvc.perform(get("/orderApi/order/1"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Order not found: Order ID 1 not found"));
    }

    @Test
    void testCancelOrder_Success() throws Exception {
        when(orderService.cancelOrder(1)).thenReturn(orderDto);

        mockMvc.perform(delete("/orderApi/order/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.orderId").value(1));
    }

    @Test
    void testCancelOrder_NotFound() throws Exception {
        when(orderService.cancelOrder(1)).thenThrow(new OrderNotFoundException("Order ID 1 not found"));

        mockMvc.perform(delete("/orderApi/order/1"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Order not found: Order ID 1 not found"));
    }

    @Test
    void testUpdateOrder_Success() throws Exception {
        when(orderService.updateOrder(any(OrderDto.class))).thenReturn(orderDto);

        mockMvc.perform(put("/orderApi/order")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(orderDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.orderId").value(1));
    }

    @Test
    void testUpdateOrder_NotFound() throws Exception {
        when(orderService.updateOrder(any(OrderDto.class)))
                .thenThrow(new OrderNotFoundException("Order ID 1 not found"));

        mockMvc.perform(put("/orderApi/order")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(orderDto)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Order not found: Order ID 1 not found"));
    }

    @Test
    void testGetAllOrders_Success() throws Exception {
        when(orderService.getAllOrders()).thenReturn(List.of(orderDto));

        mockMvc.perform(get("/orderApi/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1));
    }

    @Test
    void testGetAllOrders_EmptyList() throws Exception {
        when(orderService.getAllOrders()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/orderApi/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(0));
    }
}
