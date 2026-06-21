package com.mercadolivre.comparison.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mercadolivre.comparison.entity.Product;
import com.mercadolivre.comparison.exception.ProductNotFoundException;
import com.mercadolivre.comparison.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository repository;
    private final ObjectMapper objectMapper;

    public ProductService(ProductRepository repository, ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found: " + id));
    }

    // Compara produtos pelos IDs, opcionalmente filtrando quais campos retornar
    public List<Map<String, Object>> compare(List<Long> ids, Set<String> fields) {
        if (ids == null || ids.isEmpty()) {
            throw new IllegalArgumentException("At least one product ID is required");
        }

        List<Product> products = repository.findAllById(ids);
        if (products.isEmpty()) {
            throw new ProductNotFoundException("No products found for the given IDs");
        }

        return products.stream()
                .map(this::toMap)
                .map(map -> filterFields(map, fields))
                .toList();
    }

    private Map<String, Object> toMap(Product product) {
        return objectMapper.convertValue(product, new TypeReference<>() {});
    }

    // Retorna apenas os campos solicitados; se nenhum campo for especificado, retorna todos
    private Map<String, Object> filterFields(Map<String, Object> map, Set<String> fields) {
        if (fields == null || fields.isEmpty()) return map;
        return map.entrySet().stream()
                .filter(e -> fields.contains(e.getKey()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }
}
