package com.fnb.order_service.config;

import com.fnb.order_service.dto.OrderEvent;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class KafkaProducer {

    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, OrderEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrderCreatedEvent(OrderEvent event) {
        CompletableFuture<SendResult<String, OrderEvent>> future = kafkaTemplate.send("order-created", event);

        future.whenComplete((result, ex) -> {
            if (ex != null) {
                // Something went wrong
                System.err.println("Failed to send event: " + ex.getMessage());
            } else {
                // Successfully sent
                RecordMetadata metadata = result.getRecordMetadata();
                System.out.println("Sent event to topic " + metadata.topic() + " partition " + metadata.partition());
            }
        });
    }
}