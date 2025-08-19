package com.productapp.service;

import com.productapp.dao.ProductDao;
import com.productapp.dto.InventoryDto;
import com.productapp.dto.ProductDto;
import com.productapp.entites.Product;
import com.productapp.exceptions.ProductNotFoundException;
import com.productapp.utils.conversion;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService
{
    private ProductDao productDao;
    private InventoryProxyService inventoryProxyService;
    private Logger logger = LoggerFactory.getLogger(ProductServiceImpl.class);
    @Autowired
    public ProductServiceImpl(ProductDao productDao, InventoryProxyService inventoryProxyService)
    {
        this.productDao = productDao;
        this.inventoryProxyService = inventoryProxyService;
    }

    @Override
    public ProductDto createProduct(ProductDto productDto)
    {
        Product product = conversion.toProduct(productDto);
        productDao.save(product);
        logger.info("Product saved successfully(service layer)");
        return conversion.toProductDto(product);
    }

    @Override
    public ProductDto getProductById(String productId)
    {
        Product product = productDao.findById(productId).get();
        if(product != null)
        {
            logger.info("Product found successfully(service layer)");
            return conversion.toProductDto(product);
        }
        else
        {
            logger.error("Product not found");
            throw new ProductNotFoundException("Product not found");
        }
    }

    @Override
    public ProductDto getProductByProductCode(String productCode) {
        Product product = productDao.findByProductCode(productCode);
        if(product != null)
        {
            logger.info("Product found successfully(service layer)");
            return conversion.toProductDto(product);
        }
        else
        {
            logger.error("Product not found");
            throw new ProductNotFoundException("Product not found");
        }
    }

    @Override
    public ProductDto updateProduct(ProductDto productDto)
    {
        Product product_new = conversion.toProduct(productDto);
        Product product_old = productDao.findById(product_new.getId()).get();
        product_old.setName(product_new.getName());
        product_old.setPrice(product_new.getPrice());
        productDao.save(product_old);
        logger.info("Product updated successfully(service layer)");
        return conversion.toProductDto(product_old);

    }

    @Override
    public void deleteProduct(String productCode)
    {
        Product product = productDao.findByProductCode(productCode);
        if(product == null)
        {
            throw new ProductNotFoundException("Product not found");
        }
        else
        {
            productDao.deleteByProductCode(productCode);
            InventoryDto inventoryDto= inventoryProxyService.getInventoryByProductCode(productCode);
            if(inventoryDto != null)
            {
                inventoryProxyService.deleteByProductCode(productCode);
            }
            logger.info("Product deleted successfully(service layer)");
        }


    }

    @Override
    public ProductDto getProductByName(String productName)
    {
        Product product = productDao.findByName(productName);
        if(product != null)
        {
            logger.info("Product found successfully(service layer)");
            return conversion.toProductDto(product);
        }
        else
        {
            logger.error("Product not found");
            throw new ProductNotFoundException("Product not found");
        }
    }

    @Override
    public List<ProductDto> getAllProducts()
    {
        List<Product> products = productDao.findAll();
        List<ProductDto> productDto;
        productDto = products.stream().map(conversion::toProductDto).toList();
        return productDto;
    }

}
