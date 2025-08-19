package com.invertoryapp.controller;

import com.invertoryapp.dto.ErrorDetails;
import com.invertoryapp.dto.InventoryDto;
import com.invertoryapp.exception.ExceedsAvailableQuantityException;
import com.invertoryapp.exception.InventoryAlreadyExistsException;
import com.invertoryapp.exception.InventoryNotFoundException;
import com.invertoryapp.exception.ProductNotFoundException;
import com.invertoryapp.service.InventoryService;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventoryApi")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @PostMapping("/inventory")
    public ResponseEntity<?> addInventory(@RequestBody InventoryDto inventoryDto) {
        try {
            InventoryDto savedInventory = inventoryService.addInventory(inventoryDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedInventory);
        } catch (ProductNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorDetails("Error adding inventory as the product is not found", HttpStatus.NOT_FOUND.value()));
        } catch (InventoryAlreadyExistsException e)
        {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(new ErrorDetails("Inventory already exists for the product", HttpStatus.CONFLICT.value()));
        }
        catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorDetails("Product not found", HttpStatus.NOT_FOUND.value()));
        }
    }

    @DeleteMapping("/inventory/{id}")
    public ResponseEntity<?> deleteInventory(@PathVariable int id) {
        try {
            inventoryService.deleteInventory(id);
            return ResponseEntity.ok("Inventory deleted successfully.");
        } catch (InventoryNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorDetails("Inventory not found: " + e.getMessage(), HttpStatus.NOT_FOUND.value()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorDetails("Error deleting inventory.", HttpStatus.INTERNAL_SERVER_ERROR.value()));
        }
    }

    @GetMapping("/inventory/{id}")
    public ResponseEntity<?> getInventory(@PathVariable int id) {
        try {
            InventoryDto inventory = inventoryService.getInventory(id);
            return ResponseEntity.ok(inventory);
        } catch (InventoryNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorDetails("Inventory not found: " + e.getMessage(), HttpStatus.NOT_FOUND.value()));
        }
    }

    @GetMapping("/product/{productCode}")
    public ResponseEntity<?> getInventoryByProductCode(@PathVariable String productCode) {
        try {
            InventoryDto inventory = inventoryService.getInventoryByProductCode(productCode);
            return ResponseEntity.ok(inventory);
        } catch (InventoryNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorDetails("Inventory not found for product code: " + productCode, HttpStatus.NOT_FOUND.value()));
        }
    }

    @GetMapping("/inventories")
    public ResponseEntity<List<InventoryDto>> getAllInventories() {
        List<InventoryDto> inventories = inventoryService.getAllInventories();
        return ResponseEntity.ok(inventories);
    }

    @DeleteMapping("/product/{productCode}")
    public ResponseEntity<?> deleteByProductCode(@PathVariable String productCode) {
        try {
            inventoryService.deleteByProductCode(productCode);
            return ResponseEntity.ok("Inventory deleted successfully.");
        } catch (InventoryNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorDetails("Inventory not found for product code: " + productCode, HttpStatus.NOT_FOUND.value()));
        } catch (ProductNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorDetails("Product not found: " + e.getMessage(), HttpStatus.NOT_FOUND.value()));
        }
    }

    @PutMapping("/addQuantity/{productCode}/{quantity}")
    public ResponseEntity<?> addQuantityToInventory(@PathVariable String productCode, @PathVariable int quantity) {
        try {
            InventoryDto inventory = inventoryService.addQuantityToInventory(productCode, quantity);
            return ResponseEntity.ok(inventory);
        } catch (InventoryNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorDetails("Inventory not found for product code: " + productCode, HttpStatus.NOT_FOUND.value()));
        } catch (ProductNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorDetails("Error adding inventory as the product is not found", HttpStatus.NOT_FOUND.value()));
        }
    }

    @PutMapping("/subtractQuantity/{productCode}/{quantity}")
    public ResponseEntity<?> subtractQuantityFromInventory(@PathVariable String productCode, @PathVariable int quantity) {
        try {
            InventoryDto inventory = inventoryService.subtractQuantityFromInventory(productCode, quantity);
            return ResponseEntity.ok(inventory);
        } catch (InventoryNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorDetails("Inventory not found for product code: " + productCode, HttpStatus.NOT_FOUND.value()));
        } catch (ProductNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorDetails("Product not found: " + e.getMessage(), HttpStatus.NOT_FOUND.value()));
        } catch (ExceedsAvailableQuantityException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorDetails("Quantity exceeds available quantity: " + e.getMessage(), HttpStatus.BAD_REQUEST.value()));
        }
    }
}
