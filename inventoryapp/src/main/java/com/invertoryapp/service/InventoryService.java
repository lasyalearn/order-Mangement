package com.invertoryapp.service;


import com.invertoryapp.dto.InventoryDto;

import java.util.List;

public interface InventoryService
{
    public InventoryDto addInventory(InventoryDto inventoryDto);
    //public InventoryDto updateInventory(InventoryDto inventoryDto);
    public void deleteInventory(int inventoryId);
    public InventoryDto getInventory(int inventoryId);
    public InventoryDto getInventoryByProductCode(String productCode);
    public List<InventoryDto> getAllInventories();
    public void deleteByProductCode(String productCode);
    public InventoryDto addQuantityToInventory(String productCode, int quantity);
    public InventoryDto subtractQuantityFromInventory(String productCode, int quantity);
    //public InventoryDto updateInventory(InventoryDto inventoryDto);

}
