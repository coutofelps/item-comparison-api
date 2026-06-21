package com.mercadolivre.comparison.controller;

import com.mercadolivre.comparison.entity.Product;
import com.mercadolivre.comparison.exception.ProductNotFoundException;
import com.mercadolivre.comparison.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService service;

    private final Product sampleProduct = Product.builder()
            .id(1L).name("Galaxy S24").price(BigDecimal.valueOf(5999.99)).build();

    @Test
    void findAll_returns200() throws Exception {
        when(service.findAll()).thenReturn(List.of(sampleProduct));

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Galaxy S24"));
    }

    @Test
    void findById_returns200() throws Exception {
        when(service.findById(1L)).thenReturn(sampleProduct);

        mockMvc.perform(get("/api/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Galaxy S24"));
    }

    @Test
    void findById_returns404WhenNotFound() throws Exception {
        when(service.findById(99L)).thenThrow(new ProductNotFoundException("Product not found: 99"));

        mockMvc.perform(get("/api/products/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Product not found: 99"));
    }

    @Test
    void compare_returns200() throws Exception {
        when(service.compare(eq(List.of(1L, 2L)), isNull()))
                .thenReturn(List.of(
                        Map.of("name", "Galaxy S24", "price", 5999.99),
                        Map.of("name", "iPhone 15", "price", 8999.99)
                ));

        mockMvc.perform(get("/api/products/compare").param("ids", "1", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Galaxy S24"))
                .andExpect(jsonPath("$[1].name").value("iPhone 15"));
    }

    @Test
    void compare_withFields_returns200() throws Exception {
        when(service.compare(eq(List.of(1L)), eq(Set.of("name"))))
                .thenReturn(List.of(Map.of("name", "Galaxy S24")));

        mockMvc.perform(get("/api/products/compare")
                        .param("ids", "1")
                        .param("fields", "name"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Galaxy S24"));
    }

    @Test
    void compare_returns400WhenInvalid() throws Exception {
        when(service.compare(anyList(), any()))
                .thenThrow(new IllegalArgumentException("At least one product ID is required"));

        mockMvc.perform(get("/api/products/compare").param("ids", "1"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("At least one product ID is required"));
    }

    @Test
    void compare_returns404WhenNoProductsFound() throws Exception {
        when(service.compare(anyList(), any()))
                .thenThrow(new ProductNotFoundException("No products found for the given IDs"));

        mockMvc.perform(get("/api/products/compare").param("ids", "99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("No products found for the given IDs"));
    }
}
