package com.example.orderprocessmanagement.OrderController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.orderprocessmanagement.Dto.CreateOrder;
import com.example.orderprocessmanagement.Dto.OrderDetails;
import com.example.orderprocessmanagement.Dto.OrderDto;
import com.example.orderprocessmanagement.Dto.OrderResponse;
import com.example.orderprocessmanagement.Dto.OrderUpdateRequest;
import com.example.orderprocessmanagement.Entity.Order;
import com.example.orderprocessmanagement.OrderService.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

	@Autowired
	private OrderService orderService;

	@PostMapping("/create-order")
	public ResponseEntity<OrderResponse> createOrder(@RequestBody CreateOrder order) {
		return ResponseEntity.ok(orderService.createOrder(order));
	}

	@GetMapping("/get-order")
	public ResponseEntity<OrderResponse> getOrder(@RequestParam(name = "id", required=true) String  id) {
		return ResponseEntity.ok(orderService.getOrderById(Long.valueOf(id)));
	}

	@PutMapping("/update-status")
	public ResponseEntity<OrderResponse> updateStatus(@RequestBody OrderUpdateRequest updateRequest) {
		return ResponseEntity.ok(orderService.updateStatus(updateRequest.getOrderId(), updateRequest.getStatus()));
	}

	@GetMapping("/get-orders")
	public ResponseEntity<OrderDetails> listOrders(@RequestParam(name = "status",required = false) String status) {
		return ResponseEntity.ok(orderService.listOrders(status));
	}

	@DeleteMapping("/cancel-order")
	public ResponseEntity<OrderResponse> cancelOrder(@RequestParam(name = "id",required=true) Long id) {
		return ResponseEntity.ok(orderService.cancelOrder(Long.valueOf(id)));
	}

}
