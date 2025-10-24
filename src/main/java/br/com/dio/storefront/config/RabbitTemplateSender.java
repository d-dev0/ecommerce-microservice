package br.com.dio.storefront.config;

import br.com.dio.storefront.dto.StockStatusMessage;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class RabbitTemplateSender {
    private final RabbitTemplate template;
    private final Queue queue;

    public RabbitTemplateSender(RabbitTemplate template, Queue queue) {
        this.template = template;
        this.queue = queue;
    }

    public void sendChangeAvailability(StockStatusMessage msg) {
        template.convertAndSend(queue.getName(), msg);
    }
}
