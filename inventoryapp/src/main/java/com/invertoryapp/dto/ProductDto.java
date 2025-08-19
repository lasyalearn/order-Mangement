package com.invertoryapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto
{
    private String id;
    private String productCode;
    private String name;
    private BigDecimal price;
}
