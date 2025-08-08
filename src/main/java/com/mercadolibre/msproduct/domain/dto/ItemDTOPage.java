package com.mercadolibre.msproduct.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Schema(name = "ItemDTOPage")
public class ItemDTOPage extends PageImpl<ItemDTO> {
    public ItemDTOPage(List<ItemDTO> content) {
        super(content);
    }

    public ItemDTOPage(List<ItemDTO> content, Pageable pageable, long total) {
        super(content, pageable, total);
    }

    public ItemDTOPage() {
        super(List.of());
    }
}