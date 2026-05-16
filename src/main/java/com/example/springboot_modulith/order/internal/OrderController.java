package com.example.springboot_modulith.order.internal;

import com.example.springboot_modulith.order.Order;
import com.example.springboot_modulith.order.OrderEvent;
import com.example.springboot_modulith.order.OrderStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Slf4j
public class OrderController {
    final ApplicationEventPublisher publisher;

    @PostMapping("/one")
    @Transactional
    ResponseEntity<String> create(@RequestBody Order order) {
        log.info("### Creating order {}", order);
        publisher.publishEvent(new OrderEvent(OrderStatus.NEW, order));
        return ResponseEntity.ok().build();
    }
}

