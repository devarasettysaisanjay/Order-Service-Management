package com.example.orderprocessmanagement.Dto;

import java.util.ArrayList;
import java.util.List;

public class CreateOrder {
	
	public String  customerName;
	public  List<OrderItemDto> items = new ArrayList<>();
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public List<OrderItemDto> getItems() {
		return items;
	}
	public void setItems(List<OrderItemDto> items) {
		this.items = items;
	}
	


}
