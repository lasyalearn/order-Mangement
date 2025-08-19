package com.productapp.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.UniqueElements;
import org.springframework.data.annotation.Id;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto
{
    private String id;
    @NotBlank
    private String name;
    private String productCode;
    @NotNull
    private BigDecimal price;
    public ProductDto(String name, BigDecimal price, String productCode)
    {
        this.name = name;
        this.price = price;
        this.productCode = productCode;
    }
}
