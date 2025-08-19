package com.invertoryapp.dao;

import com.invertoryapp.entites.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryDao extends JpaRepository<Inventory, Integer>
{
    public Inventory findByProductCode(String productCode);
}
