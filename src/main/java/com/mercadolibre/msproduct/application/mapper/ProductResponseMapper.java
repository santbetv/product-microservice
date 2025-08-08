package com.mercadolibre.msproduct.application.mapper;

import com.mercadolibre.msproduct.domain.dto.ItemDTO;
import com.mercadolibre.msproduct.domain.entity.Item;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;

@Mapper(componentModel = "spring")
public interface ProductResponseMapper {

    @Mapping(source = "price.currency", target = "currency")
    @Mapping(source = "price.amount", target = "amount")
    @Mapping(source = "price.decimals", target = "decimals")

    @Mapping(source = "stock.available", target = "available")
    @Mapping(source = "stock.soldQuantity", target = "soldQuantity")

    @Mapping(source = "reviews.averageRating", target = "averageRating")
    @Mapping(source = "reviews.totalReviews", target = "totalReviews")
    @Mapping(source = "reviews.topComments", target = "topComments")

    @Mapping(source = "seller.registrationDate", target = "seller.registrationDate", dateFormat = "yyyy-MM-dd")
    ItemDTO toItemDTO(Item item);
    
    default Page<ItemDTO> toItemDTOPage(Page<Item> page) {
        return page.map(this::toItemDTO);
    }
}
