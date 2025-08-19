package com.orderapp.service;


import com.orderapp.config.FeignConfig;
import com.orderapp.dto.InventoryDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@Service
@FeignClient(name = "inventoryapp", url = "http://localhost:8090/OMS/inventoryApi",configuration = FeignConfig.class)
//@FeignClient(name = "inventoryapp", url = "http://localhost:8090/OMS/inventoryApi")
public interface InventoryProxyService
{
    @GetMapping("/product/{productCode}")
    public InventoryDto getInventoryByProductCode(@PathVariable String productCode);
    @PutMapping("/addQuantity/{productCode}/{quantity}")
    public InventoryDto addQuantityToInventory(@PathVariable String productCode, @PathVariable int quantity);
    @PutMapping("/subtractQuantity/{productCode}/{quantity}")
    public InventoryDto subtractQuantityFromInventory(@PathVariable String productCode, @PathVariable int quantity);
}
