package com.mercadolibre.msproduct.domain.repository;


import com.mercadolibre.msproduct.domain.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    // aquí podrías añadir queries personalizadas si las necesitas
}

