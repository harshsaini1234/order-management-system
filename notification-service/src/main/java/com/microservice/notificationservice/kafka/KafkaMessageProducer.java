package com.microservice.notificationservice.kafka;

import com.microservice.notificationservice.kafka.dto.KafkaDemoMessage;
//import jakarta.websocket.SendResult;
import org.springframework.kafka.support.SendResult;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class KafkaMessageProducer {
    private final KafkaTemplate<Object,Object> kafkaTemplate;

    @Value("${app.kafka.topic}")
    private String topicName;

    public void sendMessage(KafkaDemoMessage message){
        CompletableFuture<SendResult<Object,Object>> future = kafkaTemplate.send(topicName,message);
        future.whenComplete((result,exception)->{
            if (exception==null){
                System.out.println("Message published successfully to topic: "+topicName);
                System.out.println("Partition: "+result.getRecordMetadata().offset());
            }
            else {
                System.out.println("Failed to publish message: "+exception.getMessage());
            }
        });
    }

}
