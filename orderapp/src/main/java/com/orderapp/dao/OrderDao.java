package com.orderapp.dao;

import com.orderapp.entites.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderDao extends JpaRepository<Order, Integer>
{
    public  Order findByOrderId(int orderId);
}
