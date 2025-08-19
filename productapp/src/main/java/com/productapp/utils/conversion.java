package com.productapp.utils;

import com.productapp.dto.ProductDto;
import com.productapp.entites.Product;

public class conversion
{
    public static Product toProduct(ProductDto productDto)
    {
        Product product = new Product();
        product.setId(productDto.getId());
        product.setProductCode(productDto.getProductCode());
        product.setName(productDto.getName());
        product.setPrice(productDto.getPrice());
        return product;
    }
    public static ProductDto toProductDto(Product product)
    {
        ProductDto productDto = new ProductDto();
        productDto.setId(product.getId());
        productDto.setProductCode(product.getProductCode());
        productDto.setName(product.getName());
        productDto.setPrice(product.getPrice());
        return productDto;
    }
}
