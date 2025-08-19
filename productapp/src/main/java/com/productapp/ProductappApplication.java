package com.productapp;

import com.productapp.dao.ProductDao;
import com.productapp.entites.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

import java.math.BigDecimal;
@EnableFeignClients("com.productapp.service")
@SpringBootApplication
public class ProductappApplication implements CommandLineRunner {
	@Autowired
	ProductDao productDao;
	public static void main(String[] args) {
		SpringApplication.run(ProductappApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception
	{

//		productDao.save(new Product("Laptop",new BigDecimal(50000),"S001"));
//		productDao.save(new Product("Mobile", new BigDecimal(10000),"S002"));
//		productDao.save(new Product("Tablet", new BigDecimal(15000),"S003"));
		System.out.println("================================================================");
		productDao.findAll().forEach(System.out::println);
		System.out.println("================================================================");

	}
}
