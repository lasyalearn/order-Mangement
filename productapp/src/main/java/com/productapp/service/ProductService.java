package com.productapp.service;

import com.productapp.dto.ProductDto;

import java.util.List;

public interface ProductService
{
    public ProductDto createProduct(ProductDto productDto);
    public ProductDto getProductById(String productId);
    public ProductDto getProductByProductCode(String productCode);
    public ProductDto updateProduct(ProductDto productDto);
    public void deleteProduct(String productCode);
    public ProductDto getProductByName(String productName);
    public List<ProductDto> getAllProducts();

}
