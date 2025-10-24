package br.com.dio.storefront.service.impl;

import br.com.dio.storefront.dto.StockStatusMessage;
import br.com.dio.storefront.service.IProductService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ProductChangeAvailabilityConsumerImpl {

    private final IProductService service;

    public ProductChangeAvailabilityConsumerImpl(IProductService service) {
        this.service = service;
    }

    @RabbitListener(queues = "${rabbit.queue.product-change-availability:product.change.availability}")
    public void receive(final StockStatusMessage message) {
        if (message == null || message.getId() == null) return;
        service.changeActivated(message.getId(), message.getActive());
    }
}
