package com.productapp.service;

import com.productapp.config.FeignConfig;
import com.productapp.dto.InventoryDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Service
@FeignClient(name = "inventoryapp", url = "http://localhost:8090/OMS/inventoryApi",configuration = FeignConfig.class)
//@FeignClient(name = "inventoryapp", url = "http://localhost:8090/OMS/inventoryApi")
public interface InventoryProxyService
{
    @GetMapping("/product/{productCode}")
    public InventoryDto getInventoryByProductCode(@PathVariable String productCode);
    @DeleteMapping("/product/{productCode}")
    public void deleteByProductCode(@PathVariable String productCode);
}
