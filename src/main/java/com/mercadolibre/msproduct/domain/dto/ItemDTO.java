package com.mercadolibre.msproduct.domain.dto;

import java.math.BigDecimal;
import java.util.List;

public record ItemDTO(
        Long id,
        String title,
        String description,

        // Price
        String currency,
        BigDecimal amount,
        Integer decimals,

        // Pictures
        List<String> pictures,

        // Attributes
        List<AttributeDTO> attributes,

        // Seller
        SellerDTO seller,

        // Shipping
        ShippingDto shipping,

        // Stock
        Integer available,
        Integer soldQuantity,

        // Categories
        List<String> categories,

        // Reviews
        Double averageRating,
        Integer totalReviews,
        List<String> topComments
) {
    public boolean hasStock() {
        return available != null && available > 0;
    }

    public String getFormattedPrice() {
        if (amount != null && currency != null) {
            return String.format("%s %.2f", currency, amount);
        }
        return "Precio no disponible";
    }
}

