package com.productapp.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.productapp.dao.ProductDao;
import com.productapp.dto.ProductDto;
import com.productapp.exceptions.InventoryServiceDownException;
import com.productapp.exceptions.ProductNotFoundException;
import com.productapp.service.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@ExtendWith(SpringExtension.class)
@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductDao productDao;

    @MockBean
    private ProductService productService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateProduct_Success() throws Exception {
        ProductDto productDto = new ProductDto("1", "Camera", "D001", new BigDecimal("1000.00"));

        when(productService.createProduct(any(ProductDto.class))).thenReturn(productDto);

        mockMvc.perform(post("/productApi/product")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(productDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.name").value("Camera"));
    }
    @Test
    void testGetProductById_Success() throws Exception {
        ProductDto productDto = new ProductDto("1", "Camera", "D001", new BigDecimal("1000.00"));

        when(productService.getProductById("1")).thenReturn(productDto);

        mockMvc.perform(get("/productApi/product/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.name").value("Camera"));
    }
    @Test
    void testGetAllProducts_Success() throws Exception {
        List<ProductDto> products = Arrays.asList(
                new ProductDto("1", "Camera", "D001", new BigDecimal("1000.00")),
                new ProductDto("2", "Phone", "D002", new BigDecimal("500.00"))
        );

        when(productService.getAllProducts()).thenReturn(products);

        mockMvc.perform(get("/productApi/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2))
                .andExpect(jsonPath("$[0].name").value("Camera"))
                .andExpect(jsonPath("$[1].name").value("Phone"));
    }

    @Test
    void testUpdateProduct_Success() throws Exception {
        ProductDto updatedProductDto = new ProductDto("1", "Updated Camera", "D001", new BigDecimal("1200.00"));

        when(productService.updateProduct(any(ProductDto.class))).thenReturn(updatedProductDto);

        mockMvc.perform(put("/productApi/product")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedProductDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Camera"))
                .andExpect(jsonPath("$.price").value(1200.00));
    }
    @Test
    void testDeleteProduct_Success() throws Exception {
        doNothing().when(productService).deleteProduct("1");

        mockMvc.perform(delete("/productApi/product/1"))
                .andExpect(status().isNoContent());
    }
}