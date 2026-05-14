package com.anthony.lab.service;

import com.anthony.lab.dto.ChatMessageEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class EventProducer {

    private final RabbitTemplate rabbitTemplate;
    private final KafkaTemplate<String, ChatMessageEvent> kafkaTemplate;

    public static final String RABBIT_QUEUE = "q.chat.archive";
    public static final String KAFKA_TOPIC = "t.chat.telemetry";

    @Autowired
    public EventProducer(RabbitTemplate rabbitTemplate, KafkaTemplate<String, ChatMessageEvent> kafkaTemplate) {
        this.rabbitTemplate = rabbitTemplate;
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEvent(ChatMessageEvent event) {
        // Publish to RabbitMQ
        try {
            rabbitTemplate.convertAndSend(RABBIT_QUEUE, event);
        } catch (Exception e) {
            System.err.println("Failed to send to RabbitMQ: " + e.getMessage());
        }

        // Publish to Kafka
        try {
            kafkaTemplate.send(KAFKA_TOPIC, event);
        } catch (Exception e) {
            System.err.println("Failed to send to Kafka: " + e.getMessage());
        }
    }
}
