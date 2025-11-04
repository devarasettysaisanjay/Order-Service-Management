package com.example.orderprocessmanagement.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.orderprocessmanagement.Entity.Order;

public interface OrderRepository  extends JpaRepository<Order, Long>{
	
    List<Order> findByStatus(String  status);


}
