package com.mercadolivre.comparison.converter;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Map;

// Converte Map<String, Object> para JSON (TEXT) na persistência H2
@Converter
public class SpecificationsConverter implements AttributeConverter<Map<String, Object>, String> {

    private final ObjectMapper mapper;

    public SpecificationsConverter() {
        this.mapper = new ObjectMapper();
    }

    // Construtor para injeção em testes
    SpecificationsConverter(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    @Override
    public String convertToDatabaseColumn(Map<String, Object> attribute) {
        if (attribute == null) return null;
        try {
            return mapper.writeValueAsString(attribute);
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("Cannot serialize specifications", e);
        }
    }

    @Override
    public Map<String, Object> convertToEntityAttribute(String dbData) {
        if (dbData == null) return null;
        try {
            return mapper.readValue(dbData, new TypeReference<>() {});
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("Cannot deserialize specifications", e);
        }
    }
}
