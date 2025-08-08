package com.mercadolibre.msproduct.application.service.impl;

import com.mercadolibre.msproduct.application.mapper.ProductResponseMapper;
import com.mercadolibre.msproduct.application.service.ItemService;
import com.mercadolibre.msproduct.domain.dto.ItemDTO;
import com.mercadolibre.msproduct.domain.entity.Item;
import com.mercadolibre.msproduct.domain.repository.ItemRepository;
import com.mercadolibre.msproduct.infrastructure.common.exception.BussinesRuleException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ItemServiceImpl implements ItemService {
    private final ItemRepository itemRepository;
    private final ProductResponseMapper productResponseMapper;

    public ItemServiceImpl(ItemRepository itemRepository, ProductResponseMapper productResponseMapper) {
        this.itemRepository = itemRepository;
        this.productResponseMapper = productResponseMapper;
    }

    @Override
    public ItemDTO loadItemDetail(Long id) throws BussinesRuleException {
        Optional<Item> itemOptional = itemRepository.findById(id);
        return itemOptional.map(productResponseMapper::toItemDTO).orElseThrow(() -> new BussinesRuleException(
                1L,
                "001",
                "Prodcut con id " + id + " no encontrado",
                HttpStatus.NOT_FOUND
        ));
    }

    @Override
    public Page<ItemDTO> findAllItems(Pageable pageable) {
        Page<Item> page = itemRepository.findAll(pageable);
        return productResponseMapper.toItemDTOPage(page);
    }
}
