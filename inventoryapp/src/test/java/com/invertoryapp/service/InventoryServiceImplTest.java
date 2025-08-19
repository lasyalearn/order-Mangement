package com.invertoryapp.service;


import com.invertoryapp.dao.InventoryDao;
import com.invertoryapp.dto.InventoryDto;
import com.invertoryapp.dto.ProductDto;
import com.invertoryapp.entites.Inventory;
import com.invertoryapp.exception.InventoryAlreadyExistsException;
import com.invertoryapp.exception.InventoryNotFoundException;
import com.invertoryapp.exception.ProductNotFoundException;
import com.invertoryapp.utils.conversion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.NoSuchElementException;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InventoryServiceImplTest {

    @Mock
    private InventoryDao inventoryDao;
    @Mock
    private conversion conversion;
    @Mock
    private ProductProxyService productProxyService;

    @InjectMocks
    private InventoryServiceImpl inventoryService;

    private Inventory inventory;
    private InventoryDto inventoryDto;

    @BeforeEach
    void setUp() {
        inventory = new Inventory();
        inventory.setId(1);
        inventory.setProductCode("P123");
        inventory.setQuantity(10);

        inventoryDto = new InventoryDto();
        inventoryDto.setProductCode("P123");
        inventoryDto.setQuantity(10);
    }

    @Test
    void addInventory_shouldThrowException_whenProductNotFound() {
        when(productProxyService.getProductByProductCode("P123")).thenReturn(null);

        assertThatThrownBy(() -> inventoryService.addInventory(inventoryDto))
                .isInstanceOf(ProductNotFoundException.class)
                .hasMessageContaining("Product with code P123 not found.");
    }

    @Test
    void addInventory_shouldThrowException_whenInventoryAlreadyExists() {
        when(productProxyService.getProductByProductCode("P123")).thenReturn(new ProductDto());
        when(inventoryDao.findByProductCode("P123")).thenReturn(inventory);

        assertThatThrownBy(() -> inventoryService.addInventory(inventoryDto))
                .isInstanceOf(InventoryAlreadyExistsException.class)
                .hasMessageContaining("Inventory already exists for product: P123");
    }

    @Test
    void addInventory_shouldSaveInventory_whenValid() {
        when(productProxyService.getProductByProductCode("P123")).thenReturn(new ProductDto());
        when(inventoryDao.findByProductCode("P123")).thenReturn(null);
        when(inventoryDao.save(any(Inventory.class))).thenReturn(inventory);

        InventoryDto savedInventory = inventoryService.addInventory(inventoryDto);

        assertThat(savedInventory).isNotNull();
        assertThat(savedInventory.getProductCode()).isEqualTo("P123");
        assertThat(savedInventory.getQuantity()).isEqualTo(10);
        verify(inventoryDao, times(1)).save(any(Inventory.class));
    }

    @Test
    void getInventory_shouldThrowException_whenNotFound() {
        when(inventoryDao.findById(1)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> inventoryService.getInventory(1))
                .isInstanceOf(NoSuchElementException.class);
    }


    @Test
    void deleteInventory_shouldDelete_whenInventoryExists() {
        when(inventoryDao.findById(1)).thenReturn(Optional.of(inventory));

        inventoryService.deleteInventory(1);

        verify(inventoryDao, times(1)).delete(inventory);
    }
}
