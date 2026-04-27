package com.kafka.learn.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties("kafka")
public class KafkaCustomProperties {

    private String invoiceTopic;
}
