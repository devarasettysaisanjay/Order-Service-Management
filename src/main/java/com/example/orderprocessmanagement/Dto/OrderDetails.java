package com.example.orderprocessmanagement.Dto;

import java.util.List;

public class OrderDetails {
	
	public List<OrderDto> orderDetails;
	public boolean success;
	public String message;
	public List<OrderDto> getOrderDetails() {
		return orderDetails;
	}
	public void setOrderDetails(List<OrderDto> orderDetails) {
		this.orderDetails = orderDetails;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
	

}
