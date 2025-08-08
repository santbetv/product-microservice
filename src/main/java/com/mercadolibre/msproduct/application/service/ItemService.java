package com.mercadolibre.msproduct.application.service;

import com.mercadolibre.msproduct.domain.dto.ItemDTO;
import com.mercadolibre.msproduct.infrastructure.common.exception.BussinesRuleException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;

public interface ItemService {
    ItemDTO loadItemDetail(Long id) throws BussinesRuleException;

    @EntityGraph(attributePaths = {"seller"})
    Page<ItemDTO> findAllItems(Pageable pageable);
}
