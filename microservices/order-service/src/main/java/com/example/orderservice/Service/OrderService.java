package com.example.orderservice.Service;

import com.example.orderservice.dao.OrderDao;
import com.example.orderservice.dao.OrderItemDao;
import com.example.orderservice.events.SnsEventSender;
import com.example.orderservice.events.SqsEventSender;
import com.example.orderservice.modal.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderDao orderDao;

    private final OrderItemDao orderItemDao;

    private final SnsEventSender snsEventSender;

    private final SqsEventSender sqsEventSender;

    @Value("${aws.sns.name}")
    private String snsTopicName;

    @Value("${aws.sqs.name}")
    private String sqsQueueName;

    public Order placeOrder(Order order) {
        var savedOrder = orderDao.save(order);
        var savedItems = orderItemDao.saveAll(order.getItems());
        savedOrder.setItems(savedItems);
        sqsEventSender.sendEvent(sqsQueueName, savedOrder);
        return savedOrder;
    }

    public void sqsTest() {
        sqsEventSender.sendEvent(sqsQueueName, "testing this queue");
    }

    public void snsTest() {
        snsEventSender.sendEvent(snsTopicName, "testing this queue with sns: " + snsTopicName);
    }
}
