package com.adi.ProductsMicroservice.service;

import com.adi.ProductsMicroservice.model.Product;
import com.adi.core.ProductCreatedEvent;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
public class ProductServiceImpl implements ProductService{

    private KafkaTemplate<String,ProductCreatedEvent> kafkaTemplate;
    private final Logger LOGGER= LoggerFactory.getLogger(this.getClass());
    private final String TOPIC_NAME="product-created-events-topic";

    @Autowired
    public ProductServiceImpl(KafkaTemplate<String,ProductCreatedEvent> kafkaTemplate){
        this.kafkaTemplate=kafkaTemplate;
    }

    @Override
    public String createProduct(Product product) {
        String productId= UUID.randomUUID().toString();
        ProductCreatedEvent productCreatedEvent=new ProductCreatedEvent(productId,product.getTitle(),product.getPrice(),product.getQuantity());
        ProducerRecord<String,ProductCreatedEvent> record=new ProducerRecord<>(TOPIC_NAME,productId,productCreatedEvent);
        record.headers().add("messageId",UUID.randomUUID().toString().getBytes());
        //synchronous
        try{
            SendResult<String,ProductCreatedEvent> result=kafkaTemplate.send(record).get();
            LOGGER.info("Message sent successfully "+result.getRecordMetadata());
            LOGGER.info("Topic: "+result.getRecordMetadata().topic());
            LOGGER.info("Partition: "+result.getRecordMetadata().partition());
            LOGGER.info("Offset "+result.getRecordMetadata().offset());
            LOGGER.info("Timestamp "+result.getRecordMetadata().timestamp());
        }
        catch (Exception e){
            LOGGER.error("Failed to send a message "+e.getMessage());
        }

//        //Asynchronous
//        CompletableFuture<SendResult<String,ProductCreatedEvent>> future=kafkaTemplate.send("product-created-events-topic",productId,productCreatedEvent);
//        future.whenComplete((result,exception)->
//        {
//            if(exception!=null)
//                LOGGER.error("Failed to send a message "+exception.getMessage());
//            else{
//                LOGGER.info("Message sent successfully "+result.getRecordMetadata());
//                LOGGER.info("Message sent successfully "+result.getRecordMetadata());
//                LOGGER.info("Topic: "+result.getRecordMetadata().topic());
//                LOGGER.info("Partition: "+result.getRecordMetadata().partition());
//                LOGGER.info("Offset "+result.getRecordMetadata().offset());
//                LOGGER.info("Timestamp "+result.getRecordMetadata().timestamp());
//            }
//        });

        LOGGER.info("Returning the productId");
        return productId;
    }
}
