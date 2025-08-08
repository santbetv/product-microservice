package com.mercadolibre.msproduct.domain.dto;

public record AttributeDTO(
        String name,
        String value
) {
    public AttributeDTO {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Attribute name cannot be null or empty");
        }
    }
}
