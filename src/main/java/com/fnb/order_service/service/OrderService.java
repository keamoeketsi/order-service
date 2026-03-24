package com.fnb.order_service.service;

import com.fnb.order_service.dto.OrderRequest;
import com.fnb.order_service.model.Order;

import java.util.List;

public interface OrderService {

    Order createOrder(OrderRequest request);

    List<Order> getAllOrders();

    List<Order> getOrdersByCustomer(Long customerId);

    Order updateOrderStatus(Long orderId, String status);
}