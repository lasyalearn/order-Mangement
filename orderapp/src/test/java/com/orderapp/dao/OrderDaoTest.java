package com.orderapp.dao;
import com.orderapp.entites.Order;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;


import com.orderapp.entites.Order;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@Testcontainers
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@DataJpaTest
class OrderDaoTest {

    @Container
    static MySQLContainer<?> mysqlContainer = new MySQLContainer<>("mysql:8.0")
            .withDatabaseName("testdb")
            .withUsername("testuser")
            .withPassword("testpass");

    @DynamicPropertySource
    static void configureProperties(org.springframework.test.context.DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", mysqlContainer::getJdbcUrl);
        registry.add("spring.datasource.username", mysqlContainer::getUsername);
        registry.add("spring.datasource.password", mysqlContainer::getPassword);
    }

    @Autowired
    private OrderDao orderDao;

    @BeforeEach
    void setUp() {
        orderDao.deleteAll(); // Clean up before each test

        Order order1 = new Order("P123", 2, new BigDecimal("99.99"), "Updated", "Laptop", new BigDecimal("199.98"), "customer1@example.com");
        Order order2 = new Order("P456", 1, new BigDecimal("50.00"), "Canceled", "Phone", new BigDecimal("50.00"), "customer2@example.com");
        Order order3 = new Order("P789", 3, new BigDecimal("20.00"), "Delivered", "Headphones", new BigDecimal("60.00"), "customer3@example.com");

        orderDao.save(order1);
        orderDao.save(order2);
        orderDao.save(order3);
    }

    @Test
    void testSaveAndFindOrder() {
        Order order = new Order("P111", 5, new BigDecimal("10.00"), "Pending", "USB Cable", new BigDecimal("50.00"), "customer@example.com");
        Order savedOrder = orderDao.save(order);

        assertThat(savedOrder).isNotNull();
        assertThat(savedOrder.getOrderId()).isGreaterThan(0);

        Optional<Order> fetchedOrder = orderDao.findById(savedOrder.getOrderId());
        assertThat(fetchedOrder).isPresent();
        assertThat(fetchedOrder.get().getProductCode()).isEqualTo("P111");
    }

    @Test
    void testFindByOrderId() {
        Order order = new Order("P222", 2, new BigDecimal("30.00"), "Shipped", "Mouse", new BigDecimal("60.00"), "test@customer.com");
        Order savedOrder = orderDao.save(order);

        Order foundOrder = orderDao.findByOrderId(savedOrder.getOrderId());
        assertThat(foundOrder).isNotNull();
        assertThat(foundOrder.getProductName()).isEqualTo("Mouse");
    }

    @Test
    void testFindAllOrders() {
        List<Order> orders = orderDao.findAll();

        assertThat(orders).isNotNull();
        assertThat(orders.size()).isEqualTo(3);
        assertThat(orders).extracting(Order::getProductCode).contains("P123", "P456", "P789");
    }
}

//@Testcontainers
//@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
//@DataJpaTest
//class OrderDaoTest {
//
//    @Container
//    static MySQLContainer<?> mysqlContainer = new MySQLContainer<>("mysql:8.0")
//            .withDatabaseName("testdb")
//            .withUsername("testuser")
//            .withPassword("testpass");
//
//    @DynamicPropertySource
//    static void configureProperties(org.springframework.test.context.DynamicPropertyRegistry registry) {
//        registry.add("spring.datasource.url", mysqlContainer::getJdbcUrl);
//        registry.add("spring.datasource.username", mysqlContainer::getUsername);
//        registry.add("spring.datasource.password", mysqlContainer::getPassword);
//    }
//
//    @Autowired
//    private OrderDao orderDao;
//
//    @Test
//    void testSaveAndFindOrder() {
//        Order order = new Order("P123", 2, new BigDecimal("99.99"), "Updated", "Laptop", new BigDecimal("199.98"), "customer@example.com");
//        Order savedOrder = orderDao.save(order);
//
//        assertThat(savedOrder).isNotNull();
//        assertThat(savedOrder.getOrderId()).isGreaterThan(0);
//
//        Optional<Order> fetchedOrder = orderDao.findById(savedOrder.getOrderId());
//        assertThat(fetchedOrder).isPresent();
//        assertThat(fetchedOrder.get().getProductCode()).isEqualTo("P123");
//    }
//
//    @Test
//    void testFindByOrderId() {
//        Order order = new Order("P456", 1, new BigDecimal("50.00"), "Canceled", "Phone", new BigDecimal("50.00"), "test@customer.com");
//        Order savedOrder = orderDao.save(order);
//
//        Order foundOrder = orderDao.findByOrderId(savedOrder.getOrderId());
//        assertThat(foundOrder).isNotNull();
//        assertThat(foundOrder.getProductName()).isEqualTo("Phone");
//    }
//}
