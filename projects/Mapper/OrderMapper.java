package com.example.projects.Mapper;

import com.example.projects.Dto.OrderDto;
import com.example.projects.Entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {CustomerMapper.class, ProductMapper.class})
public interface OrderMapper {

    OrderDto toDto(Order order);

    @Mapping(target = "customer", ignore = true)
    @Mapping(target = "products", ignore = true)
    Order toEntity(OrderDto dto);
}
