package com.orderapp.dto;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDto
{
    private int orderId;
    @NotBlank
    private String productCode;
    private int quantity;
    private BigDecimal price;
    private String orderStatus;
    private String productName;
    private BigDecimal totalPrice;
    @Getter
    @NotNull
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
