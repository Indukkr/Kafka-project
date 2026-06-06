package com.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ConsumerKafkaController {

    @KafkaListener(topics = "indu", groupId = "indu-group")
    public void getMessage(String message) {
        System.out.println("Received Message: " + message);
    }
}