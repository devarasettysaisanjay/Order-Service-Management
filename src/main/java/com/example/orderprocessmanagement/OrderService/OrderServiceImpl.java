package com.example.orderprocessmanagement.OrderService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.example.orderprocessmanagement.Constants.Constants;
import com.example.orderprocessmanagement.Dto.CreateOrder;
import com.example.orderprocessmanagement.Dto.OrderDetails;
import com.example.orderprocessmanagement.Dto.OrderDto;
import com.example.orderprocessmanagement.Dto.OrderItemDto;
import com.example.orderprocessmanagement.Dto.OrderResponse;
import com.example.orderprocessmanagement.Entity.Order;
import com.example.orderprocessmanagement.Entity.OrderItem;
import com.example.orderprocessmanagement.Repository.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class OrderServiceImpl implements OrderService {
    private static final Logger logger = LoggerFactory.getLogger(OrderServiceImpl.class);


	@Autowired
	OrderRepository orderRepository;

	public OrderResponse createOrder(CreateOrder orderdto) {
		OrderResponse response = convertDtoToEntity(orderdto);
		return response;

	}

	private OrderResponse convertDtoToEntity(CreateOrder orderdto) {
		OrderResponse response = new OrderResponse();
		Order order = new Order();
		try {
		order.setCustomerName(orderdto.getCustomerName());
		List<OrderItem> items = new ArrayList<>();
		if (!CollectionUtils.isEmpty(orderdto.getItems())) {
			orderdto.getItems().forEach(orderItem -> {
				OrderItem orderItemEntity = new OrderItem();
				orderItemEntity.setPrice(orderItem.getPrice());
				orderItemEntity.setProductName(orderItem.getProductName());
				orderItemEntity.setQuantity(orderItem.getQuantity());
				orderItemEntity.setOrder(order);
				items.add(orderItemEntity);
			});
		}
		order.setItems(items);
		order.setStatus("PENDING");
		orderRepository.save(order);
		response=preapreOrderResponse(order);
		response.setMessage("Successfully Order was Placed");
		response.setSuccess(Boolean.TRUE);
		}
		catch(Exception ex) {
			logger.error("Exception occurred while creating Order" );
			response.setMessage("Failed to Create Order");
			response.setSuccess(Boolean.FALSE);
		}
		return response;
	}
	
	public OrderResponse preapreOrderResponse(Order order) {
		OrderResponse response = new OrderResponse();
		response.setOrderId(order.getId().intValue());
		response.setStatus(order.getStatus());
		response.setCustomerName(order.getCustomerName());
		List<OrderItemDto> itemList = new ArrayList<>();
		response.setOrderId(order.getId().intValue());
		if (!CollectionUtils.isEmpty(order.getItems())) {
			order.getItems().forEach(orderItem -> {
				OrderItemDto orderItemdto = new OrderItemDto();
				orderItemdto.setPrice(orderItem.getPrice());
				orderItemdto.setProductName(orderItem.getProductName());
				orderItemdto.setQuantity(orderItem.getQuantity());
				itemList.add(orderItemdto);

			});
		}
		response.setItems(itemList);
		return response;
	}
	
	

	@Override
	public OrderResponse getOrderById(Long id) {
		OrderResponse response = new OrderResponse();
		Order order = null;
		try {
			Optional<Order> oporder = orderRepository.findById(id);
			if (oporder.isPresent()) {
				order = oporder.get();
				response = preapreOrderResponse(order);

				if (response.getOrderId() != 0) {
					response.setSuccess(Boolean.TRUE);
					response.setMessage("Successfully fetched the Results");

				}
			} else {
				response.setSuccess(Boolean.TRUE);
				response.setMessage("Order not found");
			}
		} catch (Exception ex) {
			response.setSuccess(Boolean.FALSE);
			response.setMessage("Failed to get Results");
		}
		return response;
	}

	@Override
	public OrderResponse updateStatus(Long id, String status) {
		List<String> statusList = Constants.STATUS_LIST;
		OrderResponse response = new OrderResponse();
		try {
			if (statusList.contains(status)) {
				Optional<Order> oporder = orderRepository.findById(id);
				Order order = null;
				if (oporder.isPresent()) {
					order = oporder.get();
					order.setStatus(status);
					orderRepository.save(order);
					response.setOrderId(order.getId().intValue());
					response.setStatus(status);
					response.setSuccess(Boolean.TRUE);
					response.setMessage("Successfully updated the status for OrderId " + order.getId());
				} else {
					response.setSuccess(Boolean.TRUE);
					response.setMessage("Order not found");
				}
			} else {
				response.setSuccess(Boolean.TRUE);
				response.setMessage("The Entered  status is INVALID ");
			}
		} catch (Exception ex) {
			response.setSuccess(Boolean.FALSE);
			response.setMessage("Failed to Update Status ");
		}
		return response;

	}

	public OrderDetails listOrders(String status) {
		OrderDetails response = new OrderDetails();
		List<Order> dborderList = null;
		List<OrderDto> orderList = new ArrayList<>();
		if (StringUtils.isEmpty(status)) {
			dborderList = orderRepository.findAll();
			if (!CollectionUtils.isEmpty(dborderList)) {
				prepareOrderResponse(dborderList, orderList);

			}
		} else {
			dborderList = orderRepository.findByStatus(status);
			if (!CollectionUtils.isEmpty(dborderList)) {
				prepareOrderResponse(dborderList, orderList);
			}
		}
		if (!CollectionUtils.isEmpty(orderList)) {
			response.setOrderDetails(orderList);
			response.setSuccess(Boolean.TRUE);
			response.setMessage("Successfully  frtched the results");

		} else {
			response.setOrderDetails(orderList);
			response.setSuccess(Boolean.TRUE);
			response.setMessage("No Data Found");

		}
		return response;
	}

	private void prepareOrderResponse(List<Order> dborderList, List<OrderDto> orderList) {
		dborderList.stream().forEach(order -> {
			OrderDto orderDto = new OrderDto();
			orderDto.setStatus(order.getStatus());
			orderDto.setOrderId(order.getId());
			orderDto.setCustomerName(order.getCustomerName());
			List<OrderItemDto> itemList = new ArrayList<>();
			List<OrderItemDto> items = new ArrayList<>();
			if (!CollectionUtils.isEmpty(order.getItems())) {
				order.getItems().forEach(item -> {
					OrderItemDto orderItemdto = new OrderItemDto();
					orderItemdto.setPrice(item.getPrice());
					orderItemdto.setProductName(item.getProductName());
					orderItemdto.setQuantity(item.getQuantity());
					itemList.add(orderItemdto);
				});
			}

			orderDto.setItems(itemList);
			orderList.add(orderDto);
		});
	}

	public OrderResponse cancelOrder(Long id) {
		OrderResponse response = new OrderResponse();
		Order order = null;
		try {
			Optional<Order> oporder = orderRepository.findById(id);
			if (oporder.isPresent()) {
				order = oporder.get();
			} else {
				response.setSuccess(Boolean.TRUE);
				response.setMessage("Order not found");
				return response;
			}
			if (order.getStatus() != Constants.PENDING) {
				response.setSuccess(Boolean.TRUE);
				response.setStatus(order.getStatus());
				response.setMessage("Only PENDING orders can be cancelled");
				return response;
			}
			order.setStatus(Constants.CANCELLED);
			orderRepository.save(order);
			
			response.setOrderId(order.getId().intValue());
			response.setStatus(Constants.CANCELLED);
			response.setSuccess(Boolean.TRUE);
			response.setMessage("Successfully Cancelled the Order with id " + order.getId());
		} catch (Exception ex) {
			response.setSuccess(Boolean.FALSE);
			response.setMessage("Failed to Cancel the Order");
		}
		return response;

	}
}
