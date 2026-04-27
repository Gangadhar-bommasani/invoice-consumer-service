package com.kafka.learn.producer;

import org.springframework.messaging.Message;

public interface InvoiceConsumer {

    void fetchEvent(Message<String> invoiceEvent);
}
