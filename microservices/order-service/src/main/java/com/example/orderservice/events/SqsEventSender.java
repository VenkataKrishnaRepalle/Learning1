package com.example.orderservice.events;

import io.awspring.cloud.sqs.operations.SqsTemplate;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SqsEventSender {

    private final SqsTemplate sqsTemplate;

    public void sendEvent(String queueName, Object event) {
        Message<?> message = MessageBuilder.withPayload(event).build();
        sqsTemplate.send(queueName, message);
    }
}
