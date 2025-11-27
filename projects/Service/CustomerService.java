package com.example.projects.Service;

import com.example.projects.Dto.CustomerDto;

import java.util.List;

public interface CustomerService {
    List<CustomerDto> getCustomers();
    CustomerDto getCustomer(String id);
    CustomerDto addCustomer(CustomerDto dto);
    CustomerDto updateCustomer(String id, CustomerDto dto);
    boolean deleteCustomer(String id);
}