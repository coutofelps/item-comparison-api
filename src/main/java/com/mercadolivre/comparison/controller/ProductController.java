package com.mercadolivre.comparison.controller;

import com.mercadolivre.comparison.entity.Product;
import com.mercadolivre.comparison.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // Lista todos os produtos disponíveis no inventário
    @GetMapping
    public ResponseEntity<List<Product>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // Retorna os detalhes de um produto específico pelo ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    // Compara múltiplos produtos, permitindo filtrar quais campos exibir
    @GetMapping("/compare")
    public ResponseEntity<List<Map<String, Object>>> compare(
            @RequestParam List<Long> ids,
            @RequestParam(required = false) Set<String> fields) {
        return ResponseEntity.ok(service.compare(ids, fields));
    }
}
