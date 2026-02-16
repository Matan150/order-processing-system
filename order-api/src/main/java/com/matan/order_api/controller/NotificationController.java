package com.matan.order_api.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.matan.order_api.model.NotificationRequest;
import com.matan.order_api.service.NotificationProducerService;


@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    @Autowired
    private NotificationProducerService producerService;

    @PostMapping("/send")
    public ResponseEntity<String> sendNotification(@RequestBody NotificationRequest request) {
            //Set a unique ID for tracking if user didn't provide one
            if (request.getId() == null) {
                request.setId(UUID.randomUUID().toString());            
            }
            
            producerService.publishNotification(request);
            
            return ResponseEntity.status(HttpStatus.ACCEPTED).body("In Queue ID: "+ request.getId());
        }
    

}
