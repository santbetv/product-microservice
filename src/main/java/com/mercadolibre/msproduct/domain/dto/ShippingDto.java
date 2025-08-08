package com.mercadolibre.msproduct.domain.dto;

public record ShippingDto(String mode,
                          Boolean freeShipping,
                          String estimatedDelivery) {
}
