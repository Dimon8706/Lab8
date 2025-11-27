package com.example.projects.Dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class OrderDto {
    private String id;
    private int amount;
    private String status;

    private CustomerDto customer;

    private List<ProductDto> products;
}