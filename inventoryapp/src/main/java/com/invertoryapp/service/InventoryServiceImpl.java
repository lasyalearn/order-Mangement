package com.invertoryapp.service;

import com.invertoryapp.dao.InventoryDao;
import com.invertoryapp.dto.InventoryDto;
import com.invertoryapp.dto.ProductDto;
import com.invertoryapp.entites.Inventory;
import com.invertoryapp.exception.ExceedsAvailableQuantityException;
import com.invertoryapp.exception.InventoryAlreadyExistsException;
import com.invertoryapp.exception.InventoryNotFoundException;
import com.invertoryapp.exception.ProductNotFoundException;
import com.invertoryapp.utils.conversion;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class InventoryServiceImpl implements InventoryService
{
    private InventoryDao inventoryDao;
    private ProductProxyService productProxyService;

    @Autowired
    public InventoryServiceImpl(InventoryDao inventoryDao, ProductProxyService productProxyService) {
        this.productProxyService = productProxyService;
        this.inventoryDao = inventoryDao;
    }
    @Override
//    public InventoryDto addInventory(InventoryDto inventoryDto)
//    {
//       Inventory inventory = conversion.toInventory(inventoryDto);
//       inventoryDao.save(inventory);
//       return conversion.toInventoryDto(inventory);
//    }
    public InventoryDto addInventory(InventoryDto inventoryDto) {
        ProductDto productDto = productProxyService.getProductByProductCode(inventoryDto.getProductCode());
        if (productDto == null) {
            throw new ProductNotFoundException("Product with code " + inventoryDto.getProductCode() + " not found.");
        }

        Inventory existingInventory = inventoryDao.findByProductCode(inventoryDto.getProductCode());
        if (existingInventory != null) {
            throw new InventoryAlreadyExistsException("Inventory already exists for product: " + inventoryDto.getProductCode());
        }

        Inventory inventory = conversion.toInventory(inventoryDto);
        inventoryDao.save(inventory);

        return conversion.toInventoryDto(inventory);
    }


//    @Override
//    public InventoryDto updateInventory(InventoryDto inventoryDto)
//    {
//        Inventory inventory = conversion.toInventory(inventoryDto);
//        inventoryDao.save(inventory);
//        return conversion.toInventoryDto(inventory);
//
//    }

    @Override
    public void deleteInventory(int inventoryId)
    {
        Inventory inventory = inventoryDao.findById(inventoryId).get();
        inventoryDao.delete(inventory);

    }

    @Override
    public InventoryDto getInventory(int inventoryId)
    {
        Inventory inventory = inventoryDao.findById(inventoryId).get();
        return conversion.toInventoryDto(inventory);
    }

    @Override
    public InventoryDto getInventoryByProductCode(String productCode)
    {
        Inventory inventory = inventoryDao.findByProductCode(productCode);
        if(inventory == null)
        {
//            ProductDto productDto = productProxyService.getProductByProductCode(productCode);
//            if(productDto == null)
//            {
//                throw new ProductNotFoundException("Product not found");
//            }
            throw new InventoryNotFoundException("Inventory not found");
        }
        return conversion.toInventoryDto(inventory);
    }

    @Override
    public List<InventoryDto> getAllInventories()
    {
        List<Inventory> inventories = inventoryDao.findAll();
        return inventories.stream().map(conversion::toInventoryDto).toList();
    }

    @Override
    public void deleteByProductCode(String productCode)
    {
        Inventory inventory = inventoryDao.findByProductCode(productCode);
        inventoryDao.delete(inventory);
    }

    @Override
    public InventoryDto addQuantityToInventory(String productCode, int quantity)
    {
        Inventory inventory = inventoryDao.findByProductCode(productCode);
        if(inventory == null)
        {
            ProductDto productDto = productProxyService.getProductByProductCode(productCode);
            if(productDto == null)
            {
                throw new ProductNotFoundException("Product not found");
            }
            throw new InventoryNotFoundException("Inventory not found");
        }
        inventory.setQuantity(inventory.getQuantity() + quantity);
        inventoryDao.save(inventory);
        return conversion.toInventoryDto(inventory);

    }

    @Override
    public InventoryDto subtractQuantityFromInventory(String productCode, int quantity)
    {
        Inventory inventory = inventoryDao.findByProductCode(productCode);
        if(inventory == null)
        {
            ProductDto productDto = productProxyService.getProductByProductCode(productCode);
            if(productDto == null)
            {
                throw new ProductNotFoundException("Product not found");
            }
            throw new InventoryNotFoundException("Inventory not found");
        }
        int currentQuantity = inventory.getQuantity();
        if(currentQuantity < quantity)
        {
            throw new ExceedsAvailableQuantityException("Exceeds available quantity");
        }
        inventory.setQuantity(inventory.getQuantity() - quantity);
        inventoryDao.save(inventory);
        return conversion.toInventoryDto(inventory);
    }

//    @Override
//    public InventoryDto updateInventory(InventoryDto inventoryDto)
//    {
//        Inventory inventory_current = conversion.toInventory(getInventoryByProductCode(inventoryDto.getProductCode()));
//        inventory_current.setQuantity(inventoryDto.getQuantity());
//        inventoryDao.save(inventory_current);
//        return conversion.toInventoryDto(inventory_current);
//
//    }
}
