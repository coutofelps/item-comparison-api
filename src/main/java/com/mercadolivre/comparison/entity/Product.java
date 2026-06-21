package com.mercadolivre.comparison.entity;

import com.mercadolivre.comparison.converter.SpecificationsConverter;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.Map;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    private BigDecimal price;

    private String size;

    private Double weight;

    private String color;

    private String imageUrl;

    private Double rating;

    @Convert(converter = SpecificationsConverter.class)
    @Column(columnDefinition = "TEXT")
    private Map<String, Object> specifications;
}
