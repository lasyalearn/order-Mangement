package com.orderapp.service;



import com.orderapp.config.FeignConfig;
import com.orderapp.dto.ProductDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Service
@FeignClient(name = "productapp", url = "http://localhost:8080/OMS/productApi",configuration = FeignConfig.class)
//FeignClient(name = "productapp", url = "http://localhost:8080/OMS/productApi")

public interface ProductProxyService
{
    @GetMapping("/product/productCode/{productCode}")
    public ProductDto getProductByProductCode(@PathVariable String productCode);
}
