package com.kafka.learn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan("com.kafka.learn.properties")
public class InvoiceConsumerServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InvoiceConsumerServiceApplication.class, args);
	}

}
