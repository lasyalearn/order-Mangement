package com.productapp.entites;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "products")
public class Product {

    @Id
    private String id;

    @Indexed(unique = true)
    private String productCode;
    private String name;

    private BigDecimal price;


    public Product(String name, BigDecimal price, String productCode)
    {
        this.name = name;
        this.price = price;
        this.productCode = productCode;
    }
}
