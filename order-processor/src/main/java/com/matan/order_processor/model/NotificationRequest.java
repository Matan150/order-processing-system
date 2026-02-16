package com.matan.order_processor.model;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificationRequest /*implements Serializable */{
    //Serializable means that its safe to send data
    //this field is controlling the versions
    // private static final long serialVersionUID = 1L;

    private String id;
    private String type;
    private String recipient;
    private String message;
}
