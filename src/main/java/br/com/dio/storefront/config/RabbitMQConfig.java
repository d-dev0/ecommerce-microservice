package br.com.dio.storefront.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class RabbitMQConfig {

    @Value("${rabbit.queue.product-change-availability:product.change.availability}")
    private String productChangeAvailabilityQueue;

    @Bean
    public Queue productChangeAvailabilityQueue() {
        return new Queue(productChangeAvailabilityQueue, true);
    }
}
