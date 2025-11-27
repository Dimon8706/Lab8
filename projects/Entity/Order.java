package com.example.projects.Entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "orders")
@Getter
@Setter
public class Order {

    @Id
    private String id;
    private int amount;
    private String status;

    // One Order belongs to one Customer (DBRef)
    @DBRef
    private Customer customer;

    // Order may contain many Products (DBRef list) - ManyToMany like relationship
    @DBRef
    private List<Product> products;
}