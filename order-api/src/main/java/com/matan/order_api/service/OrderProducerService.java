package com.matan.order_api.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.matan.order_api.entities.OrderEntity;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OrderProducerService {
    @Autowired
    private RabbitTemplate rabbitTemplate;
    private final String exchange = "orders_exchange";
    private final String routingKey = "orders.routing.key";

    public void placeOrder(OrderEntity entity){
        log.info("placing order in RabbitMQ, ID: {}", entity.getOrderId());

        rabbitTemplate.convertAndSend(exchange, routingKey, entity);
        
        log.info("order succesfuly placed in Exchange: {}", exchange);
    }
}
