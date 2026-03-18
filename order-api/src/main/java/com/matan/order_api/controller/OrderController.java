package com.matan.order_api.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.matan.order_api.entities.OrderEntity;
import com.matan.order_api.model.OrderRequest;
import com.matan.order_api.repositories.OrderRepository;
import com.matan.order_api.service.OrderProducerService;


@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    @Autowired
    private OrderProducerService producerService;

    @Autowired
    private OrderRepository orderRepository;

    @PostMapping("/place")
    public ResponseEntity<String> sendNotification(@RequestBody OrderRequest order) {
        OrderEntity orderEntity = OrderEntity.builder()
            .orderId(UUID.randomUUID().toString())
            .productId(order.getProductId())
            .quantity(order.getQuantity())
            .customerEmail(order.getCustomerEmail())
            .status("PENDING")
            .build();

        OrderEntity savedOrder = orderRepository.save(orderEntity);
        
        producerService.placeOrder(savedOrder);
        
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Your tracking number is: "+ savedOrder.getOrderId());
    }
    
    @GetMapping("/status/{orderId}")
    public ResponseEntity<OrderEntity> getOrderStatus(@PathVariable String orderId){
        return orderRepository.findByOrderId(orderId)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{customerEmail}")
    public ResponseEntity<List<OrderEntity>> getOrdersByCustomerEmail(@PathVariable String customerEmail){
        List<OrderEntity> orders = orderRepository.findByCustomerEmail(customerEmail);
        return orders.isEmpty()?
            ResponseEntity.notFound().build():
            ResponseEntity.ok(orders);
    }
}
