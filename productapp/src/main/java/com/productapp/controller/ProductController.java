package com.productapp.controller;


import com.productapp.dto.ErrorResponse;
import com.productapp.dto.ProductDto;
import com.productapp.dto.ErrorDetails;
import com.productapp.exceptions.InvenotryNotFoundException;
import com.productapp.exceptions.InventoryServiceDownException;
import com.productapp.exceptions.ProductNotFoundException;
import com.productapp.service.ProductService;
import feign.FeignException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/productApi")
public class ProductController {
    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/product")
    public ResponseEntity<?> createProduct(@Valid @RequestBody ProductDto productDto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(productService.createProduct(productDto));
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorDetails("Error creating product", HttpStatus.INTERNAL_SERVER_ERROR.value()));
        }
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<?> getProduct(@PathVariable String productId) {
        try {
            return ResponseEntity.ok(productService.getProductById(productId));
        } catch (ProductNotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorDetails(ex.getMessage(), HttpStatus.NOT_FOUND.value()));
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorDetails("Error fetching product", HttpStatus.INTERNAL_SERVER_ERROR.value()));
        }
    }

    @PutMapping("/product")
    public ResponseEntity<?> updateProduct(@RequestBody ProductDto productDto) {
        try {
            return ResponseEntity.ok(productService.updateProduct(productDto));
        } catch (ProductNotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorDetails(ex.getMessage(), HttpStatus.NOT_FOUND.value()));
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorDetails("Error updating product", HttpStatus.INTERNAL_SERVER_ERROR.value()));
        }
    }

    @DeleteMapping("/product/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable String productId) {
        try {
            productService.deleteProduct(productId);
            return ResponseEntity.noContent().build();
        } catch (ProductNotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorDetails("Product not found", HttpStatus.NOT_FOUND.value()));
        } catch (InvenotryNotFoundException ex)
        {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ErrorDetails("Deleted the product but doesn't have inventory", HttpStatus.OK.value()));
        }catch (InventoryServiceDownException ex)
        {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(new ErrorDetails("Inventory service is down", HttpStatus.SERVICE_UNAVAILABLE.value()));
        }catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorDetails("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR.value()));
        }
    }

    @GetMapping("/product/name/{productName}")
    public ResponseEntity<?> getProductByName(@PathVariable String productName) {
        try {
            return ResponseEntity.ok(productService.getProductByName(productName));
        } catch (ProductNotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorDetails(ex.getMessage(), HttpStatus.NOT_FOUND.value()));
        }
    }

    @GetMapping("/products")
    public ResponseEntity<?> getAllProducts() {
        try {
            return ResponseEntity.ok(productService.getAllProducts());
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorDetails("Error fetching all products", HttpStatus.INTERNAL_SERVER_ERROR.value()));
        }
    }

    @GetMapping("/product/productCode/{productCode}")
    public ProductDto getProductByProductCode(@PathVariable String productCode)
    {
        ProductDto productDto = productService.getProductByProductCode(productCode);
        return productDto;
    }

}
