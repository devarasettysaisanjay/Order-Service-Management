package com.example.orderprocessmanagement.OrderService;

import java.util.List;

import com.example.orderprocessmanagement.Dto.CreateOrder;
import com.example.orderprocessmanagement.Dto.OrderDetails;
import com.example.orderprocessmanagement.Dto.OrderDto;
import com.example.orderprocessmanagement.Dto.OrderResponse;
import com.example.orderprocessmanagement.Entity.Order;


public interface OrderService {

	OrderResponse createOrder(CreateOrder order);

	OrderResponse getOrderById(Long id);

	OrderResponse updateStatus(Long id, String  status);

	OrderDetails listOrders(String status);

	OrderResponse cancelOrder(Long id);

}
