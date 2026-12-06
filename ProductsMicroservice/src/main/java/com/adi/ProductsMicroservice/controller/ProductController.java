package com.adi.ProductsMicroservice.controller;

import com.adi.ProductsMicroservice.model.Product;
import com.adi.ProductsMicroservice.service.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductServiceImpl productService;

    @Autowired
    public ProductController(ProductServiceImpl productService){
        this.productService=productService;
    }

    @PostMapping("/create")
    public ResponseEntity<String> createProduct(@RequestBody Product product){
        String productId= productService.createProduct(product);
        return new ResponseEntity<>(productId,HttpStatus.CREATED);
    }
}
