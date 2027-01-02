package com.microservice.notificationservice.kafka.dto;

import java.time.LocalDateTime;

public record KafkaDemoMessage(
        String message,
        LocalDateTime timestamp
) {
}
