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
import com.orderapp.service.InventoryProxyService;
import com.orderapp.service.OrderServiceImpl;
import com.orderapp.service.ProductProxyService;
import com.orderapp.utils.conversion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {

    @Mock
    private OrderDao orderDao;

    @Mock
    private InventoryProxyService inventoryProxyService;

    @Mock
    private ProductProxyService productProxyService;

    @Mock
    private KafkaTemplate<Object, OrderDto> kafkaTemplate;

    @InjectMocks
    private OrderServiceImpl orderService;

    private OrderDto orderDto;
    private Order order;
    private InventoryDto inventoryDto;
    private ProductDto productDto;

    @BeforeEach
    void setUp() {
        orderDto = new OrderDto();
        orderDto.setOrderId(1);
        orderDto.setProductCode("P123");
        orderDto.setQuantity(2);

        order = new Order();
        order.setOrderId(1);
        order.setProductCode("P123");
        order.setQuantity(2);

        inventoryDto = new InventoryDto();
        inventoryDto.setProductCode("P123");
        inventoryDto.setQuantity(10);

        productDto = new ProductDto();
        productDto.setProductCode("P123");
        productDto.setName("Product 123");
        productDto.setPrice(BigDecimal.valueOf(50));
    }

//    @Test
//    void testPlaceOrder_Success() {
//        when(inventoryProxyService.getInventoryByProductCode("P123")).thenReturn(inventoryDto);
//        when(productProxyService.getProductByProductCode("P123")).thenReturn(productDto);
//        when(orderDao.save(any(Order.class))).thenReturn(order);
//
//        OrderDto result = orderService.placeOrder(orderDto);
//        assertNotNull(result);
//        assertEquals("Placed", result.getOrderStatus());
//
//        verify(inventoryProxyService).subtractQuantityFromInventory("P123", 2);
//        verify(orderDao).save(any(Order.class));
//        verify(kafkaTemplate).send(anyString(), any(OrderDto.class));
//    }



    @Test
    void testPlaceOrder_InventoryNotFound() {
        when(inventoryProxyService.getInventoryByProductCode("P123")).thenThrow(new InventoryNotFoundException("Inventory not found"));

        assertThrows(InventoryNotFoundException.class, () -> orderService.placeOrder(orderDto));
    }

    @Test
    void testGetOrderById_Success() {
        when(orderDao.findByOrderId(1)).thenReturn(order);

        OrderDto result = orderService.getOrderById(1);
        assertNotNull(result);
        assertEquals(1, result.getOrderId());
    }

    @Test
    void testGetOrderById_NotFound() {
        when(orderDao.findByOrderId(1)).thenReturn(null);

        assertThrows(OrderNotFoundException.class, () -> orderService.getOrderById(1));
    }


    @Test
    void testCancelOrder_NotFound() {
        when(orderDao.findByOrderId(1)).thenReturn(null);

        assertThrows(OrderNotFoundException.class, () -> orderService.cancelOrder(1));
    }

    @Test
    void testGetAllOrders_Success() {
        when(orderDao.findAll()).thenReturn(List.of(order));

        List<OrderDto> result = orderService.getAllOrders();
        assertNotNull(result);
        assertEquals(1, result.size());
    }

    @Test
    void testGetAllOrders_NotFound() {
        when(orderDao.findAll()).thenReturn(List.of());

        assertThrows(OrderNotFoundException.class, () -> orderService.getAllOrders());
    }
}
