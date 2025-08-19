package com.productapp.dao;

import com.productapp.entites.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductDao extends MongoRepository<Product, String>
{
    public Product findByName(String name);
    public void deleteByProductCode(String productCode);
    public Product findByProductCode(String productCode);
}
