package com.matan.order_api.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.matan.order_api.model.NotificationRequest;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class NotificationProducerService {
    @Autowired
    private RabbitTemplate rabbitTemplate;
    private final String exchange = "notification_exchange";
    private final String routingKey = "notification.routing.key";

    public void publishNotification(NotificationRequest request){
        log.info("Sending message to RabbitMQ, ID: {}", request.getId());

        rabbitTemplate.convertAndSend(exchange, routingKey, request);
        
        log.info("Message succesfuly delivered to Exchange: {}", exchange);
    }
}
