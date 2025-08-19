package com.invertoryapp.dao;


import com.invertoryapp.dao.InventoryDao;
import com.invertoryapp.entites.Inventory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.assertj.core.api.Assertions.assertThat;

@Testcontainers
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@DataJpaTest
@ExtendWith(SpringExtension.class)
public class InventoryDaoTest {

    @Container
    static MySQLContainer<?> mySQLContainer = new MySQLContainer<>("mysql:8.0.34")
            .withDatabaseName("testdb")
            .withUsername("user")
            .withPassword("password");

    @DynamicPropertySource
    static void configureDatabase(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", mySQLContainer::getJdbcUrl);
        registry.add("spring.datasource.username", mySQLContainer::getUsername);
        registry.add("spring.datasource.password", mySQLContainer::getPassword);
    }

    @Autowired
    private InventoryDao inventoryDao;

    @Test
    void testSaveInventory() {
        Inventory inventory = new Inventory();
        inventory.setQuantity(10);

        Inventory savedInventory = inventoryDao.save(inventory);

        assertThat(savedInventory.getId()).isNotNull();
        assertThat(savedInventory.getQuantity()).isEqualTo(10);
    }
    @Test
    void testFindInventoryById() {
        Inventory inventory = new Inventory();
        inventory.setQuantity(20);
        Inventory savedInventory = inventoryDao.save(inventory);

        Inventory foundInventory = inventoryDao.findById(savedInventory.getId()).orElse(null);

        assertThat(foundInventory).isNotNull();
        assertThat(foundInventory.getId()).isEqualTo(savedInventory.getId());
        assertThat(foundInventory.getQuantity()).isEqualTo(20);
    }
    @Test
    void testUpdateInventory() {
        Inventory inventory = new Inventory();
        inventory.setQuantity(30);
        Inventory savedInventory = inventoryDao.save(inventory);

        savedInventory.setQuantity(50);
        Inventory updatedInventory = inventoryDao.save(savedInventory);

        assertThat(updatedInventory.getQuantity()).isEqualTo(50);
    }
    @Test
    void testDeleteInventory() {
        Inventory inventory = new Inventory();
        inventory.setQuantity(15);
        Inventory savedInventory = inventoryDao.save(inventory);

        inventoryDao.deleteById(savedInventory.getId());

        boolean exists = inventoryDao.existsById(savedInventory.getId());

        assertThat(exists).isFalse();
    }
    @Test
    void testFindAllInventories() {
        Inventory inventory1 = new Inventory();
        inventory1.setQuantity(5);
        inventoryDao.save(inventory1);

        Inventory inventory2 = new Inventory();
        inventory2.setQuantity(10);
        inventoryDao.save(inventory2);

        Iterable<Inventory> inventories = inventoryDao.findAll();

        assertThat(inventories).hasSizeGreaterThanOrEqualTo(2);
    }




}
