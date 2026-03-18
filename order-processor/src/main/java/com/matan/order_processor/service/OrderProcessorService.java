package com.matan.order_processor.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.matan.order_processor.entities.OrderEntity;
import com.matan.order_processor.repositories.OrderRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OrderProcessorService {
    @Autowired
    private OrderRepository orderRepository;

    @RabbitListener(queues = "orders_queue")
    public void handleOrder(OrderEntity entity) {
        log.info("Recieved order: {}", entity.getOrderId());
        OrderEntity order = orderRepository.findById(entity.getId())
            .orElseThrow(()-> new RuntimeException("order not found in db: " + entity.getId()));
        try{
            processingOrder(order);
            order.setStatus("CONFIRMED");
            orderRepository.save(order);
            log.info("Order {} finalized sucessfully.", order.getOrderId());
        }catch (Exception e){
            log.error("Failed to process order {}", order.getOrderId());
            order.setStatus("FAILED");
            orderRepository.save(order);
        }
    }

    private void processingOrder(OrderEntity entity) throws InterruptedException{
        log.info("communicating with warehouse for order: {}", entity.getOrderId());
        Thread.sleep(2000);
            
    }
}
