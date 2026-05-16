package com.example.springboot_modulith.notification.internal;

import com.example.springboot_modulith.order.OrderEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderEventHandler {

    @ApplicationModuleListener
    void on(@NonNull OrderEvent event) {
        log.info("##### Order event received: {}", event);
    }
}
