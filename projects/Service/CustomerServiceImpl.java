package com.example.projects.Service;

import com.example.projects.Dto.CustomerDto;
import com.example.projects.Entity.Customer;
import com.example.projects.Mapper.CustomerMapper;
import com.example.projects.Repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Override
    public List<CustomerDto> getCustomers() {
        List<Customer> customers = customerRepository.findAll();
        return customers.stream().map(customerMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public CustomerDto getCustomer(String id) {
        Customer c = customerRepository.findById(id).orElse(null);
        if (Objects.isNull(c)) return null;
        return customerMapper.toDto(c);
    }

    @Override
    public CustomerDto addCustomer(CustomerDto dto) {
        Customer c = new Customer();
        c.setName(dto.getName());
        Customer saved = customerRepository.save(c);
        return customerMapper.toDto(saved);
    }

    @Override
    public CustomerDto updateCustomer(String id, CustomerDto dto) {
        Customer exists = customerRepository.findById(id).orElse(null);
        if (Objects.isNull(exists)) return null;
        exists.setName(dto.getName());
        Customer saved = customerRepository.save(exists);
        return customerMapper.toDto(saved);
    }

    @Override
    public boolean deleteCustomer(String id) {
        Customer exists = customerRepository.findById(id).orElse(null);
        if (Objects.isNull(exists)) return false;
        customerRepository.deleteById(id);
        return true;
    }
}