package com.invertoryapp.service;


import com.invertoryapp.config.FeignConfig;
import com.invertoryapp.dto.ProductDto;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Service
//@FeignClient(name = "productapp", url = "http://localhost:8080/OMS/productApi")
@FeignClient(name = "productapp", url = "http://localhost:8080/OMS/productApi",configuration = FeignConfig.class)
public interface ProductProxyService
{
    @GetMapping("/product/productCode/{productCode}")
    public ProductDto getProductByProductCode(@PathVariable String productCode);
}
