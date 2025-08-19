package com.orderapp.dto;



import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class OrderDto
{
    private int orderId;

    private String productCode;
    private int quantity;
    private BigDecimal price;
    private String orderStatus;
    private String productName;
    private BigDecimal totalPrice;
    @Getter

    private String customerEmail;
    OrderDto(String productCode, int quantity, String customerEmail)
    {
        this.productCode = productCode;
        this.quantity = quantity;
        this.customerEmail = customerEmail;
    }
    OrderDto(String productCode, int quantity, BigDecimal price, String orderStatus, String productName, BigDecimal totalPrice, String customerEmail)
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
