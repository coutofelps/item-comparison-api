package com.mercadolivre.comparison.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mercadolivre.comparison.entity.Product;
import com.mercadolivre.comparison.exception.ProductNotFoundException;
import com.mercadolivre.comparison.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.*;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    private ProductService service;

    private Product sampleProduct;

    @BeforeEach
    void setUp() {
        service = new ProductService(repository, new ObjectMapper());
        sampleProduct = Product.builder()
                .id(1L)
                .name("Galaxy S24")
                .description("Smartphone")
                .price(BigDecimal.valueOf(5999.99))
                .size("147 x 70.6 mm")
                .weight(167.0)
                .color("Preto")
                .imageUrl("https://example.com/img.jpg")
                .rating(4.7)
                .specifications(Map.of("brand", "Samsung", "memory", "8 GB"))
                .build();
    }

    @Test
    void findAll_returnsAllProducts() {
        when(repository.findAll()).thenReturn(List.of(sampleProduct));

        List<Product> result = service.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Galaxy S24");
    }

    @Test
    void findById_returnsProduct() {
        when(repository.findById(1L)).thenReturn(Optional.of(sampleProduct));

        Product result = service.findById(1L);

        assertThat(result.getName()).isEqualTo("Galaxy S24");
    }

    @Test
    void findById_throwsWhenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById(99L))
                .isInstanceOf(ProductNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void compare_returnsAllFieldsWhenNoFilter() {
        when(repository.findAllById(List.of(1L))).thenReturn(List.of(sampleProduct));

        List<Map<String, Object>> result = service.compare(List.of(1L), null);

        assertThat(result).hasSize(1);
        assertThat(result.get(0)).containsKey("name");
        assertThat(result.get(0)).containsKey("price");
        assertThat(result.get(0)).containsKey("specifications");
    }

    @Test
    void compare_returnsFilteredFields() {
        when(repository.findAllById(List.of(1L))).thenReturn(List.of(sampleProduct));

        List<Map<String, Object>> result = service.compare(List.of(1L), Set.of("name", "price"));

        assertThat(result).hasSize(1);
        assertThat(result.get(0)).containsOnlyKeys("name", "price");
    }

    @Test
    void compare_withEmptyFieldsReturnsAll() {
        when(repository.findAllById(List.of(1L))).thenReturn(List.of(sampleProduct));

        List<Map<String, Object>> result = service.compare(List.of(1L), Set.of());

        assertThat(result).hasSize(1);
        assertThat(result.get(0)).containsKey("name");
    }

    @Test
    void compare_throwsWhenIdsNull() {
        assertThatThrownBy(() -> service.compare(null, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("At least one product ID is required");
    }

    @Test
    void compare_throwsWhenIdsEmpty() {
        assertThatThrownBy(() -> service.compare(List.of(), null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("At least one product ID is required");
    }

    @Test
    void compare_throwsWhenNoProductsFound() {
        when(repository.findAllById(List.of(99L))).thenReturn(List.of());

        assertThatThrownBy(() -> service.compare(List.of(99L), null))
                .isInstanceOf(ProductNotFoundException.class)
                .hasMessage("No products found for the given IDs");
    }

    @Test
    void compare_multipleProducts() {
        Product second = Product.builder()
                .id(2L).name("iPhone 15").price(BigDecimal.valueOf(8999.99)).build();
        when(repository.findAllById(List.of(1L, 2L))).thenReturn(List.of(sampleProduct, second));

        List<Map<String, Object>> result = service.compare(List.of(1L, 2L), Set.of("name", "price"));

        assertThat(result).hasSize(2);
    }
}
