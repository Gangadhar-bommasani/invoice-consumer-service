package com.kafka.learn.producer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class DefaultInvoiceConsumer implements InvoiceConsumer {

    @Override
    @KafkaListener(topics = "${kafka.invoice-topic}", containerFactory = "kafkaListenerContainerFactory", groupId = "${spring.kafka.consumer.group-id}")
    public void fetchEvent(Message<String> invoiceEvent) {
        log.info("Received kafka message : {}", invoiceEvent.toString());
    }
}
