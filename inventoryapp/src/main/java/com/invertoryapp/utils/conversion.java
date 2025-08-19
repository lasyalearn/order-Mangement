package com.invertoryapp.utils;

import com.invertoryapp.dto.InventoryDto;
import com.invertoryapp.entites.Inventory;

public class conversion
{
    public static InventoryDto toInventoryDto(Inventory inventory) {
        InventoryDto inventoryDto = new InventoryDto();
        inventoryDto.setId(inventory.getId());
        inventoryDto.setProductCode(inventory.getProductCode());
        inventoryDto.setQuantity(inventory.getQuantity());
        return inventoryDto;
    }

    public static Inventory toInventory(InventoryDto inventoryDto) {
        Inventory inventory = new Inventory();
        inventory.setId(inventoryDto.getId());
        inventory.setProductCode(inventoryDto.getProductCode());
        inventory.setQuantity(inventoryDto.getQuantity());
        return inventory;
    }
}
