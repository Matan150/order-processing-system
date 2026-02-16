package com.matan.order_processor.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.matan.order_processor.model.NotificationRequest;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class NotificationConsumerService {

    @RabbitListener(queues = "notification_queue")
    public void handleNotification(NotificationRequest request) {
        log.info("Recieved message from RabbitMQ");
        log.info("Processing ID: {} for {}", request.getId(), request.getRecipient());

        sendNotification(request);
    }

    private void sendNotification(NotificationRequest request) {
        try{
            Thread.sleep(3000);
            log.info("Notification succesfully sent via {}: {}", request.getType(), request.getMessage());
        } catch(InterruptedException e){
            log.info("Thread interrupted while sending notification", e);
        }
    }
}
