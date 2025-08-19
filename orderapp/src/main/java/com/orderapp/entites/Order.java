package com.orderapp.entites;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "orders")
public class Order
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int orderId;
    private String productCode;
    private int quantity;
    private BigDecimal price;
    private String orderStatus;
    private String productName;
    private String customerEmail;
    private BigDecimal totalPrice;
    Order(String productCode, int quantity, String customerEmail)
    {
        this.productCode = productCode;
        this.quantity = quantity;
        this.customerEmail = customerEmail;
    }
    public Order(String productCode, int quantity, BigDecimal price, String orderStatus, String productName, BigDecimal totalPrice, String customerEmail)
    {
        this.productCode = productCode;
        this.quantity = quantity;
        this.price = price;
        this.orderStatus = orderStatus;
        this.productName = productName;
        this.totalPrice = totalPrice;
        this.customerEmail = customerEmail;
    }

}
