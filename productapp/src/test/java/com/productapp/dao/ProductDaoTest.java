//package com.productapp.dao;
//import com.productapp.entites.Product;
//import net.bytebuddy.utility.dispatcher.JavaDispatcher;
//import org.junit.jupiter.api.AfterAll;
//import org.junit.jupiter.api.BeforeAll;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;
//import org.springframework.test.context.DynamicPropertyRegistry;
//import org.springframework.test.context.DynamicPropertySource;
//import org.testcontainers.containers.MongoDBContainer;
//import org.testcontainers.containers.wait.strategy.Wait;
//import org.testcontainers.utility.DockerImageName;
//import org.testcontainers.junit.jupiter.Testcontainers;
//import org.testcontainers.junit.jupiter.Container;
//
//import java.math.BigDecimal;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//
//@DataMongoTest
//@Testcontainers
//class ProductDaoTest {
//
//    private static final MongoDBContainer mongoDBContainer =
//            new MongoDBContainer(DockerImageName.parse("mongo:6.0"));
//
//    @BeforeAll
//    static void startContainer() {
//        mongoDBContainer.start();
//    }
//
//    @AfterAll
//    static void stopContainer() {
//        if (mongoDBContainer.isRunning()) {
//            mongoDBContainer.stop();
//        }
//    }
//
//
//    @DynamicPropertySource
//    static void setProperties(DynamicPropertyRegistry registry) {
//        registry.add("spring.data.mongodb.uri", mongoDBContainer::getReplicaSetUrl);
//    }
//
//    @Autowired
//    private ProductDao productDao;
//
//    @Test
//    void shouldSaveAndRetrieveProduct()
//    {
//
//        Product product = new Product("abc", "S123", "Laptop", new BigDecimal("1500.0"));
//        productDao.save(product);
//
//
//        Product foundProduct = productDao.findByName("Laptop");
//
//        assertNotNull(foundProduct);
//        assertEquals("S123", foundProduct.getProductCode());
//
//    }
//
//    @Test
//    void shouldFindByProductCode() {
//        // Arrange
//        Product product = new Product("abc", "S123", "Laptop", new BigDecimal("1500.0"));
//        productDao.save(product);
//
//        // Act
//        Product foundProduct = productDao.findByProductCode("S123");
//
//        // Assert
//        assertNotNull(foundProduct);
//        assertEquals("Laptop", foundProduct.getName());
//    }
//
//    @Test
//    void shouldDeleteByProductCode() {
//        // Arrange
//        Product product = new Product("abc", "S123", "Laptop", new BigDecimal("1500.0"));
//        productDao.save(product);
//
//        // Act
//        productDao.deleteByProductCode("S123");
//
//        // Assert
//        Product foundProduct = productDao.findByProductCode("S123");
//        assertNull(foundProduct);
//    }
//}
package com.productapp.dao;

import com.productapp.entites.Product;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.containers.wait.strategy.Wait;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.utility.DockerImageName;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
@DataMongoTest
class ProductDaoTest {

    @Container
    private static final MongoDBContainer mongoDBContainer =
            new MongoDBContainer(DockerImageName.parse("mongo:6.0"))
                    .waitingFor(Wait.forListeningPort());
    @BeforeAll
    static void startContainer() {
        mongoDBContainer.start();
    }

    @AfterAll
    static void stopContainer() {
        if (mongoDBContainer.isRunning()) {
            mongoDBContainer.stop();
        }
    }

    @DynamicPropertySource
    static void setProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.data.mongodb.uri", mongoDBContainer::getConnectionString); // <-- Use getConnectionString()
    }

    @Autowired
    private ProductDao productDao;

    @Test
    void shouldSaveAndRetrieveProduct() {
        Product product = new Product("abc", "S123", "Laptop", new BigDecimal("1500.0"));
        productDao.save(product);

        Product foundProduct = productDao.findByName("Laptop");

        assertNotNull(foundProduct);
        assertEquals("S123", foundProduct.getProductCode());
    }

    @Test
    void shouldFindByProductCode() {
        Product product = new Product("abc", "S123", "Laptop", new BigDecimal("1500.0"));
        productDao.save(product);

        Product foundProduct = productDao.findByProductCode("S123");

        assertNotNull(foundProduct);
        assertEquals("Laptop", foundProduct.getName());
    }

    @Test
    void shouldDeleteByProductCode() {
        Product product = new Product("abc", "S123", "Laptop", new BigDecimal("1500.0"));
        productDao.save(product);

        productDao.deleteByProductCode("S123");

        Product foundProduct = productDao.findByProductCode("S123");
        assertNull(foundProduct);
    }
}
