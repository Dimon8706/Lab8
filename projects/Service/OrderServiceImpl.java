package com.example.projects.Service;

import com.example.projects.Dto.OrderDto;
import com.example.projects.Dto.ProductDto;
import com.example.projects.Entity.Customer;
import com.example.projects.Entity.Order;
import com.example.projects.Entity.Product;
import com.example.projects.Mapper.OrderMapper;
import com.example.projects.Mapper.ProductMapper;
import com.example.projects.Repository.CustomerRepository;
import com.example.projects.Repository.OrderRepository;
import com.example.projects.Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;
    private final ProductMapper productMapper;

    @Override
    public List<OrderDto> getOrders() {
        List<Order> orders = orderRepository.findAll();
        return orders.stream()
                .map(orderMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public OrderDto getOrder(String id) {
        Order order = orderRepository.findById(id).orElse(null);
        if (Objects.isNull(order)) return null;
        return orderMapper.toDto(order);
    }

    @Override
    public OrderDto addOrder(OrderDto orderDto) {
        Order order = orderMapper.toEntity(orderDto);

        if (orderDto.getCustomer() != null && orderDto.getCustomer().getId() != null) {
            Customer customer = customerRepository.findById(orderDto.getCustomer().getId()).orElse(null);
            order.setCustomer(customer);
        }

        if (orderDto.getProducts() != null && !orderDto.getProducts().isEmpty()) {
            List<Product> products = new ArrayList<>();
            for (ProductDto pDto : orderDto.getProducts()) {
                if (pDto.getId() != null) {
                    productRepository.findById(pDto.getId()).ifPresent(products::add);
                }
            }
            order.setProducts(products);
        }

        Order saved = orderRepository.save(order);
        return orderMapper.toDto(saved);
    }

    @Override
    public OrderDto updateOrder(String id, OrderDto orderDto) {
        Order existed = orderRepository.findById(id).orElse(null);
        if (Objects.isNull(existed)) return null;

        Order toSave = orderMapper.toEntity(orderDto);
        toSave.setId(id);

        if (orderDto.getCustomer() != null && orderDto.getCustomer().getId() != null) {
            Customer customer = customerRepository.findById(orderDto.getCustomer().getId()).orElse(null);
            toSave.setCustomer(customer);
        } else {
            toSave.setCustomer(null);
        }

        if (orderDto.getProducts() != null) {
            List<Product> products = orderDto.getProducts().stream()
                    .map(pDto -> productRepository.findById(pDto.getId()).orElse(null))
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
            toSave.setProducts(products);
        } else {
            toSave.setProducts(null);
        }

        Order updated = orderRepository.save(toSave);
        return orderMapper.toDto(updated);
    }

    @Override
    public boolean deleteOrder(String id) {
        Order existed = orderRepository.findById(id).orElse(null);
        if (Objects.isNull(existed)) return false;
        orderRepository.deleteById(id);
        return true;
    }
}