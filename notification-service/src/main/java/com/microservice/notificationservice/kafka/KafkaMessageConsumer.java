package com.microservice.notificationservice.kafka;

import com.microservice.notificationservice.kafka.dto.KafkaDemoMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaMessageConsumer {

    @KafkaListener(topics = "${app.kafka.topic}",
    groupId = "${spring.kafka.consumer.group-id}")
    public void consumeMessage(KafkaDemoMessage message){
        System.out.println("Message Received from Kafka");
        System.out.println("Message: "+message.message());
        System.out.println("Timestamp: "+message.timestamp());

    }
}
