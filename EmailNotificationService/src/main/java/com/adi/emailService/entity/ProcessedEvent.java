package com.adi.emailService.entity;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "processed_events")
public class ProcessedEvent implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true)
    private String messageId;

    @Column(nullable = false)
    private String productId;

    public ProcessedEvent(){
    }

    public ProcessedEvent(String messageId,String productId){
        this.messageId=messageId;
        this.productId=productId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMessageId() {
        return messageId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }
}
