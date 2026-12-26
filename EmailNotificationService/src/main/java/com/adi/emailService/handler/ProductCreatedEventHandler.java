package com.adi.emailService.handler;

import com.adi.core.ProductCreatedEvent;
import com.adi.emailService.error.RetryableException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;


@Component
@KafkaListener(topics = "product-created-events-topic")
public class ProductCreatedEventHandler {
    @Autowired
    private RestClient restClient;
    private final Logger LOGGER= LoggerFactory.getLogger(ProductCreatedEventHandler.class);

    @KafkaHandler
    public void handleEvent(ProductCreatedEvent productCreatedEvent){
        LOGGER.info("Received a new event: "+productCreatedEvent.getTitle());
        String requestURL="http://localhost:8082/mock/200";
        try{
            LOGGER.info("received response "+restClient.get().uri(requestURL).retrieve().body(String.class));
        }
        catch (Exception ex){
            throw new RetryableException(ex);
        }
    }
}
