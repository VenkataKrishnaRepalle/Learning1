package com.example.orderservice.events;

import io.awspring.cloud.sns.core.SnsTemplate;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SnsEventSender {
    private final SnsTemplate snsTemplate;

    public void sendEvent(String topicName, Object event) {
        Message<?> message = MessageBuilder.withPayload(event).build();
        snsTemplate.send(topicName, message);
    }
}
