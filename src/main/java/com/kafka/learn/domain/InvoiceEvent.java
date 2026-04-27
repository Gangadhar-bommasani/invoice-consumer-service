package com.kafka.learn.domain;

import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.util.Date;

@Data
@Builder
@ToString
public class InvoiceEvent {

    private String invoiceId;
    private String customerId;
    private String eventType;
    private String currency;
    private Date producedAt;

}
