package com.mercadolivre.comparison.converter;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class SpecificationsConverterTest {

    private final SpecificationsConverter converter = new SpecificationsConverter();

    @Test
    void convertToDatabaseColumn_withNull_returnsNull() {
        assertThat(converter.convertToDatabaseColumn(null)).isNull();
    }

    @Test
    void convertToDatabaseColumn_withMap_returnsJson() {
        String json = converter.convertToDatabaseColumn(Map.of("brand", "Samsung"));

        assertThat(json).contains("brand").contains("Samsung");
    }

    @Test
    void convertToEntityAttribute_withNull_returnsNull() {
        assertThat(converter.convertToEntityAttribute(null)).isNull();
    }

    @Test
    void convertToEntityAttribute_withJson_returnsMap() {
        Map<String, Object> result = converter.convertToEntityAttribute("{\"brand\":\"Samsung\"}");

        assertThat(result).containsEntry("brand", "Samsung");
    }

    @Test
    void convertToEntityAttribute_withInvalidJson_throws() {
        assertThatThrownBy(() -> converter.convertToEntityAttribute("not json"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Cannot deserialize");
    }

    @Test
    void convertToDatabaseColumn_withSerializationError_throws() throws Exception {
        ObjectMapper mockMapper = mock(ObjectMapper.class);
        when(mockMapper.writeValueAsString(any()))
                .thenThrow(new JsonProcessingException("mock error") {});

        SpecificationsConverter failingConverter = new SpecificationsConverter(mockMapper);

        assertThatThrownBy(() -> failingConverter.convertToDatabaseColumn(Map.of("key", "value")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Cannot serialize");
    }
}
