package com.fnb.order_service.service;

import com.fnb.order_service.config.KafkaProducer;
import com.fnb.order_service.dto.OrderEvent;
import com.fnb.order_service.dto.OrderRequest;
import com.fnb.order_service.model.Order;
import com.fnb.order_service.model.OrderItem;
import com.fnb.order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final KafkaProducer kafkaProducer;


    public OrderServiceImpl(OrderRepository orderRepository,KafkaProducer kafkaProducer) {
        this.orderRepository = orderRepository;
        this.kafkaProducer = kafkaProducer;
    }

    @Override
    public Order createOrder(OrderRequest request) {

        Order order = Order.builder()
                .customerId(request.getCustomerId())
                .status("CREATED")
                .build();

        List<OrderItem> items = request.getItems().stream().map(i ->
                OrderItem.builder()
                        .productName(i.getProductName())
                        .quantity(i.getQuantity())
                        .price(i.getPrice())
                        .order(order)
                        .build()
        ).toList();

        order.setItems(items);

        Order savedOrder = orderRepository.save(order);

        //  CREATE EVENT
        OrderEvent event = OrderEvent.builder()
                .orderId(savedOrder.getOrderId())
                .customerId(savedOrder.getCustomerId())
                .status(savedOrder.getStatus())
                .items(request.getItems())
                .build();

        //SEND TO KAFKA
        kafkaProducer.sendOrderCreatedEvent(event);

        return savedOrder;
    }

    @Override
        public List<Order> getAllOrders() {
            return orderRepository.findAll();
        }

    @Override
        public List<Order> getOrdersByCustomer(Long customerId) {
            return orderRepository.findByCustomerId(customerId);
        }

    @Override
        public Order updateOrderStatus(Long orderId, String status) {
            Order order = orderRepository.findById(orderId)
                    .orElseThrow(() -> new RuntimeException("Order not found"));

            order.setStatus(status);
            return orderRepository.save(order);
        }
}

