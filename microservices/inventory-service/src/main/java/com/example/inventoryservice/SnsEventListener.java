package com.example.inventoryservice;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.awspring.cloud.sqs.annotation.SqsListener;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;

@Component
@Slf4j
public class SnsEventListener {

    @SqsListener("${aws.sqs.name}")
    public void handleOrderEvent(String message) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            HashMap<?,?> jsonMap = mapper.readValue(message, HashMap.class);
            Object snsMsg = jsonMap.get("Message");
            log.info("Received order event, Message field: {}", snsMsg != null ? snsMsg : message);
        } catch (Exception e) {
            log.info("Received order event as String: {}", message);
        }
    }
}
