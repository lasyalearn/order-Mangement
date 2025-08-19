package com.productapp.service;

import com.productapp.dao.ProductDao;
import com.productapp.dto.ProductDto;
import com.productapp.entites.Product;
import com.productapp.exceptions.ProductNotFoundException;
import com.productapp.utils.conversion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.testcontainers.shaded.org.apache.commons.lang3.ObjectUtils;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceImplTest {

    @Mock
    private ProductDao productRepository;
    @Mock
    private InventoryProxyService inventoryProxyService;
    @InjectMocks
    private ProductServiceImpl productService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateProduct() {
        Product mockProduct = new Product("1", "P123", "Laptop", new BigDecimal("800.00"));

        when(productRepository.save(any(Product.class))).thenReturn(mockProduct);

        ProductDto createdProduct = productService.createProduct(conversion.toProductDto(mockProduct));

        assertNotNull(createdProduct);
        assertEquals("Laptop", createdProduct.getName());
    }
    @Test
    void testGetProductById() {
        String productId = "1";
        Product mockProduct = new Product(productId, "P123", "Laptop", new BigDecimal("800.00"));

        when(productRepository.findById(productId)).thenReturn(Optional.of(mockProduct));

        ProductDto productDto = productService.getProductById(productId);

        assertNotNull(productDto);
        assertEquals("Laptop", productDto.getName());
        assertEquals("P123", productDto.getProductCode());
    }
    @Test
    void testGetProductById_NotFound() {
        String productId = "1";

        when(productRepository.findById(productId)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> productService.getProductById(productId));
    }
    @Test
    void testGetAllProducts() {
        List<Product> products = Arrays.asList(
                new Product("1", "P123", "Laptop", new BigDecimal("800.00")),
                new Product("2", "P124", "Phone", new BigDecimal("500.00"))
        );

        when(productRepository.findAll()).thenReturn(products);

        List<ProductDto> productDtos = productService.getAllProducts();

        assertNotNull(productDtos);
        assertEquals(2, productDtos.size());
        assertEquals("Laptop", productDtos.get(0).getName());
        assertEquals("Phone", productDtos.get(1).getName());
    }
    @Test
    void testUpdateProduct() {
        String productId = "1";
        Product existingProduct = new Product(productId, "P123", "Laptop", new BigDecimal("800.00"));
        Product updatedProduct = new Product(productId, "P123", "Gaming Laptop", new BigDecimal("1000.00"));

        when(productRepository.findById(productId)).thenReturn(Optional.of(existingProduct));
        when(productRepository.save(any(Product.class))).thenReturn(updatedProduct);

        ProductDto updatedProductDto = productService.updateProduct(conversion.toProductDto(updatedProduct));

        assertNotNull(updatedProductDto);
        assertEquals("Gaming Laptop", updatedProductDto.getName());
        assertEquals(new BigDecimal("1000.00"), updatedProductDto.getPrice());
    }
    @Test
    void testDeleteProduct() {
        String productCode = "P123";
        Product existingProduct = new Product("1", productCode, "Laptop", new BigDecimal("800.00"));

        // Ensure findByProductCode returns the existing product
        when(productRepository.findByProductCode(productCode)).thenReturn(existingProduct);

        // Mock deleteByProductCode() instead of delete(existingProduct)
        doNothing().when(productRepository).deleteByProductCode(productCode);

        // Call the method with productCode
        assertDoesNotThrow(() -> productService.deleteProduct(productCode));

        // Verify that deleteByProductCode() was called once
        verify(productRepository, times(1)).deleteByProductCode(productCode);
    }





}
//@ExtendWith(MockitoExtension.class)
//class ProductServiceImplTest {
//
//    @Mock
//    private ProductDao productDao;
//
//    @Mock
//    private conversion conversion;
//
//    @Mock
//    private InventoryProxyService inventoryProxyService;
//
//    @InjectMocks
//    private ProductServiceImpl productService;
//
//    private Product product;
//    private ProductDto productDto;
//
//    @BeforeEach
//    void setUp() {
//        product = new Product("1", "Laptop", "P123", new BigDecimal("800.00"));
//        productDto = new ProductDto("1", "Laptop", "P123",  new BigDecimal("800.00"));
//    }
//
//    @Test
//    void testCreateProduct() {
//        // Arrange
//        when(conversion.toProduct(productDto)).thenReturn(product);
//        when(productDao.save(product)).thenReturn(product);
//        when(conversion.toProductDto(product)).thenReturn(productDto);
//
//        // Act
//        ProductDto createdProduct = productService.createProduct(productDto);
//
//        // Assert
//        assertNotNull(createdProduct);
//        assertEquals(productDto.getId(), createdProduct.getId());
//        assertEquals(productDto.getName(), createdProduct.getName());
//        assertEquals(productDto.getPrice(), createdProduct.getPrice());
//
//        // Verify method interactions
//        verify(conversion, times(1)).toProduct(productDto);
//        verify(productDao, times(1)).save(product);
//        verify(conversion, times(1)).toProductDto(product);
//    }
//
////    @Test
////    void testGetProductById_Success() {
////        when(productDao.findById("1")).thenReturn(Optional.of(product));
////        when(conversion.toProductDto(product)).thenReturn(productDto);
////
////        ProductDto foundProduct = productService.getProductById("1");
////
////        assertNotNull(foundProduct);
////        assertEquals("Laptop", foundProduct.getName());
////        verify(productDao, times(1)).findById("1");
////    }
////
////    @Test
////    void testGetProductById_NotFound() {
////        when(productDao.findById("1")).thenReturn(Optional.empty());
////
////        assertThrows(ProductNotFoundException.class, () -> productService.getProductById("1"));
////    }
////
////    @Test
////    void testUpdateProduct_Success() {
////        when(productDao.findById("1")).thenReturn(Optional.of(product));
////        when(productDao.save(any(Product.class))).thenReturn(product);
////        when(conversion.toProductDto(product)).thenReturn(productDto);
////
////        ProductDto updatedProduct = productService.updateProduct(productDto);
////
////        assertNotNull(updatedProduct);
////        assertEquals("Laptop", updatedProduct.getName());
////        verify(productDao, times(1)).save(product);
////    }
////
////    @Test
////    void testUpdateProduct_NotFound() {
////        when(productDao.findById("1")).thenReturn(Optional.empty());
////
////        assertThrows(ProductNotFoundException.class, () -> productService.updateProduct(productDto));
////    }
////
////    @Test
////    void testDeleteProduct_Success() {
////        when(productDao.findByProductCode("P123")).thenReturn(product);
////        doNothing().when(productDao).deleteByProductCode("P123");
////
////        productService.deleteProduct("P123");
////
////        verify(productDao, times(1)).deleteByProductCode("P123");
////    }
////
////    @Test
////    void testDeleteProduct_NotFound() {
////        when(productDao.findByProductCode("P123")).thenReturn(null);
////
////        assertThrows(ProductNotFoundException.class, () -> productService.deleteProduct("P123"));
////    }
////
////    @Test
////    void testGetAllProducts() {
////        List<Product> productList = Arrays.asList(product);
////        List<ProductDto> productDtoList = Arrays.asList(productDto);
////
////        when(productDao.findAll()).thenReturn(productList);
////        when(conversion.toProductDto(product)).thenReturn(productDto);
////
////        List<ProductDto> retrievedProducts = productService.getAllProducts();
////
////        assertEquals(1, retrievedProducts.size());
////        verify(productDao, times(1)).findAll();
////    }
//}
