package com.example.projects.Service;

import com.example.projects.Dto.ProductDto;
import com.example.projects.Entity.Product;
import com.example.projects.Mapper.ProductMapper;
import com.example.projects.Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public List<ProductDto> getProducts() {
        return productRepository.findAll().stream()
                .map(productMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProductDto getProduct(String id) {
        Product p = productRepository.findById(id).orElse(null);
        if (Objects.isNull(p)) return null;
        return productMapper.toDto(p);
    }

    @Override
    public ProductDto addProduct(ProductDto dto) {
        Product p = new Product();
        p.setName(dto.getName());
        p.setPrice(dto.getPrice());
        Product saved = productRepository.save(p);
        return productMapper.toDto(saved);
    }

    @Override
    public ProductDto updateProduct(String id, ProductDto dto) {
        Product exists = productRepository.findById(id).orElse(null);
        if (Objects.isNull(exists)) return null;
        exists.setName(dto.getName());
        exists.setPrice(dto.getPrice());
        Product saved = productRepository.save(exists);
        return productMapper.toDto(saved);
    }

    @Override
    public boolean deleteProduct(String id) {
        Product exists = productRepository.findById(id).orElse(null);
        if (Objects.isNull(exists)) return false;
        productRepository.deleteById(id);
        return true;
    }
}