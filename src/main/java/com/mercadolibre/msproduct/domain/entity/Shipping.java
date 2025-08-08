package com.mercadolibre.msproduct.domain.entity;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
public class Shipping {
    private String mode;
    private Boolean freeShipping;
    private String estimatedDelivery;
}
