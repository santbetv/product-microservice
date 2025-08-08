package com.mercadolibre.msproduct.domain.dto;

public record SellerDTO(
        Long id,
        String name,
        Double reputation,
        String registrationDate
) {
    // reputacion formateada
    public String getFormattedReputation() {
        if (reputation != null) {
            return String.format("⭐ %.1f", reputation);
        }
        return "Sin calificación";
    }

    public boolean isHighReputation() {
        return reputation != null && reputation >= 4.5;
    }
}
