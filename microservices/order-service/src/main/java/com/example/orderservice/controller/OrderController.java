package com.example.orderservice.controller;

import com.example.orderservice.Service.OrderService;
import com.example.orderservice.modal.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<?> placeOrder(@RequestBody Order order) {
        var errors = order.isValid();
        if(!errors.isEmpty()) {
            return ResponseEntity.badRequest().body(errors);
        }
        return ResponseEntity.ok(orderService.placeOrder(order));
    }

    @PostMapping("/sqs/test")
    public ResponseEntity<String> sqsTest() {
        orderService.sqsTest();
        return ResponseEntity.ok("Order Service is up and running");
    }

    @PostMapping("/sns/test")
    public ResponseEntity<String> snsTest() {
        orderService.snsTest();
        return ResponseEntity.ok("Order Service is up and running");
    }
}
