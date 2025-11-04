package com.example.orderprocessmanagement.Schedular;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.example.orderprocessmanagement.Constants.Constants;
import com.example.orderprocessmanagement.Entity.Order;
import com.example.orderprocessmanagement.Repository.OrderRepository;


@Service
public class OrderSchedular {
	
	@Autowired
	OrderRepository orderRepository;

	 @Scheduled(fixedRate = 300000) // 300000 ms = 5 min
	    public void autoProcessPendingOrders() {
		 System.out.println("sanjay");
	        List<Order> pendingOrders = orderRepository.findByStatus(Constants.PENDING);
	        if (!pendingOrders.isEmpty()) {
	            pendingOrders.forEach(order -> order.setStatus(Constants.PROCESSING));
	            orderRepository.saveAll(pendingOrders);
	            System.out.println("Auto-updated " + pendingOrders.size() + " orders to PROCESSING");
	        }
	    }
}
