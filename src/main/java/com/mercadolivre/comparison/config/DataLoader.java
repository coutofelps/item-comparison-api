package com.mercadolivre.comparison.config;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mercadolivre.comparison.entity.Product;
import com.mercadolivre.comparison.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

// Carrega dados iniciais do arquivo data.json para o banco H2 em memória
@Component
public class DataLoader implements CommandLineRunner {

    private final ProductRepository repository;
    private final ObjectMapper objectMapper;

    public DataLoader(ProductRepository repository, ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    @Override
    public void run(String... args) throws Exception {
        InputStream is = getClass().getResourceAsStream("/data.json");
        List<Product> products = objectMapper.readValue(is, new TypeReference<>() {});
        repository.saveAll(products);
    }
}
