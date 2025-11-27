package com.example.projects.Service;

import com.example.projects.Dto.ProductDto;

import java.util.List;

public interface ProductService {
    List<ProductDto> getProducts();
    ProductDto getProduct(String id);
    ProductDto addProduct(ProductDto dto);
    ProductDto updateProduct(String id, ProductDto dto);
    boolean deleteProduct(String id);
}