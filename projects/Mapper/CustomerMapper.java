package com.example.projects.Mapper;

import com.example.projects.Dto.CustomerDto;
import com.example.projects.Entity.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerDto toDto(Customer customer);
    Customer toEntity(CustomerDto dto);
}
