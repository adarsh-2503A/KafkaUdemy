package com.adi.emailService.handler;

import com.adi.core.ProductCreatedEvent;
import com.adi.emailService.entity.ProcessedEvent;
import com.adi.emailService.error.NonRetryableException;
import com.adi.emailService.error.RetryableException;
import com.adi.emailService.repository.ProcessedEventRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Optional;


@Component
@KafkaListener(topics = "product-created-events-topic")
public class ProductCreatedEventHandler {
    @Autowired
    private RestClient restClient;
    @Autowired
    private ProcessedEventRepository repository;
    private final Logger LOGGER= LoggerFactory.getLogger(ProductCreatedEventHandler.class);

    @KafkaHandler
    @Transactional
    public void handleEvent(@Payload ProductCreatedEvent productCreatedEvent,
                            @Header(value = "messageId") String messageId,
                            @Header(KafkaHeaders.RECEIVED_KEY) String messageKey){
        LOGGER.info("Received a new event: "+productCreatedEvent.getTitle());

        //Check if record already exists in the database
        Optional<ProcessedEvent> existingRecord=repository.findByMessageId(messageId);

        if(existingRecord.isPresent()) {
            LOGGER.error("This message has already been processed, found a duplicate message Id " + messageId);
            return;
        }

        String requestURL="http://localhost:8082/mock/200";
        try{
            LOGGER.info("received response "+restClient.get().uri(requestURL).retrieve().body(String.class));
        }
        catch (Exception ex){
            throw new RetryableException(ex);
        }

        try {
            repository.save(new ProcessedEvent(messageId,productCreatedEvent.getProductId()));
        }
        catch (DataIntegrityViolationException ex){
            throw new NonRetryableException(ex);
        }
    }
}
