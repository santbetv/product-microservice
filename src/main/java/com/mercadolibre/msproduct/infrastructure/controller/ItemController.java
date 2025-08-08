package com.mercadolibre.msproduct.infrastructure.controller;

import com.mercadolibre.msproduct.application.service.ItemService;
import com.mercadolibre.msproduct.domain.dto.ItemDTO;
import com.mercadolibre.msproduct.domain.dto.ItemDTOPage;
import com.mercadolibre.msproduct.infrastructure.common.exception.BussinesRuleException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@Tag(name = "Product RestController API", description = "This API service all functionality for management Product RestController")
@RestController
@RequestMapping("/api")
public class ItemController {
    private final ItemService service;

    public ItemController(ItemService service) {
        this.service = service;
    }


    @Operation(
            summary = "Listar productos",
            description = "Retorna una página de productos con soporte de paginación y ordenamiento."
    )
    @Parameters({
            @Parameter(name = "page", description = "Número de página (0-based).", example = "0"),
            @Parameter(name = "size", description = "Tamaño de página.", example = "10"),
            @Parameter(name = "sort", description = "Propiedad por la que ordenar.", example = "id"),
            @Parameter(
                    name = "dir",
                    description = "Dirección de orden.",
                    schema = @Schema(implementation = Sort.Direction.class),
                    example = "ASC"
            )
    })
    @ApiResponse(
            responseCode = "200",
            description = "Página de productos.",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ItemDTOPage.class) // ver clase abajo
            )
    )
    @GetMapping("/product")
    public Page<ItemDTO> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "ASC") Sort.Direction dir
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(dir, sort));
        return service.findAllItems(pageable);
    }

    @Operation(
            summary = "Obtener detalle de un producto",
            description = "Devuelve el producto correspondiente al ID indicado."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Producto encontrado.",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = ItemDTO.class))
    )
    @ApiResponse(responseCode = "404", description = "Producto no encontrado.")
    @GetMapping("/product/{id}")
    public ResponseEntity<ItemDTO> getItem(
            @Parameter(description = "ID del producto", example = "1")
            @PathVariable Long id
    ) throws BussinesRuleException {
        ItemDTO item = service.loadItemDetail(id);
        return ResponseEntity.ok(item);
    }
}
