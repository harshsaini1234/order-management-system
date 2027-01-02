package com.microservice.notificationservice.kafka;

import com.microservice.notificationservice.kafka.dto.KafkaDemoMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/kafka")
public class KafkaDemoController {

    private final KafkaMessageProducer kafkaMessageProducer;


    @PostMapping("/publish")
    public ResponseEntity<String> publishMessage(@RequestBody KafkaDemoMessage request){
        KafkaDemoMessage message = new KafkaDemoMessage(
                request.message(),
                LocalDateTime.now()
        );
        kafkaMessageProducer.sendMessage(message);
        return ResponseEntity.accepted().body("Message submitted for publishing to Kafka");

    }

}
