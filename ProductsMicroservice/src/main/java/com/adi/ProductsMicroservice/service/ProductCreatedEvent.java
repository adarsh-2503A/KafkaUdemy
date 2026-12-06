package com.adi.ProductsMicroservice.service;

public class ProductCreatedEvent {
    private String productId;
    private String title;
    private Double price;
    private Integer quantity;

    public ProductCreatedEvent(String productId, String title, Double price, Integer quantity) {
        this.productId = productId;
        this.title = title;
        this.price = price;
        this.quantity = quantity;
    }

    public ProductCreatedEvent(){

    }

    public String getProductId(){
        return productId;
    }

    public void setProductId(String productId){
        this.productId=productId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
