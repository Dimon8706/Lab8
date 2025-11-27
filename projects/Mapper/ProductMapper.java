package com.example.projects.Mapper;

import com.example.projects.Dto.ProductDto;
import com.example.projects.Entity.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductDto toDto(Product product);
    Product toEntity(ProductDto dto);
}
