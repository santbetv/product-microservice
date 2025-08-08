package com.mercadolibre.msproduct.infrastructure.controller;


import com.mercadolibre.msproduct.application.service.ItemService;
import com.mercadolibre.msproduct.domain.dto.ItemDTO;
import com.mercadolibre.msproduct.infrastructure.common.exception.BussinesRuleException;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = ItemController.class)
class ItemControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ItemService service;

    @Test
    void listReturnsPagedItemsOk() throws Exception {
        // Arrange
        ItemDTO dto = new ItemDTO(
                1L,
                "Smartphone XYZ",
                "Pantalla 6.5\", 128 GB, camara 48 MP",
                "ARS",
                new BigDecimal("49999.00"),
                0,
                List.of("https://example.com/smartphone1.jpg"),
                List.of(),
                null,
                null,
                12,
                250,
                List.of("Electronicos", "Celulares y Smartphones", "Samsung"),
                4.3,
                124,
                List.of("Excelente calidad de camara")
        );
        Page<ItemDTO> page = new PageImpl<>(List.of(dto), PageRequest.of(0, 10), 1);

        Mockito.when(service.findAllItems(any(Pageable.class))).thenReturn(page);

        // Act & Assert
        mockMvc.perform(get("/api/product")
                        .param("page", "0")
                        .param("size", "10")
                        .param("sort", "id")
                        .param("dir", "ASC"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalElements").value(1))
                .andExpect(jsonPath("$.content[0].id").value(1))
                .andExpect(jsonPath("$.content[0].title").value("Smartphone XYZ"));
    }

    @Test
    void getItemNotFoundReturns404() throws Exception {
        // Arrange
        Mockito.when(service.loadItemDetail(99L))
                .thenThrow(new BussinesRuleException(
                        1L, "001", "Prodcut con id 99 no encontrado", HttpStatus.NOT_FOUND));

        // Act & Assert
        mockMvc.perform(get("/api/product/99"))
                .andExpect(status().isNotFound());
    }

}