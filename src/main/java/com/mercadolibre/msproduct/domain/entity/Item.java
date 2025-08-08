package com.mercadolibre.msproduct.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "items")
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    @Column(length = 2000)
    private String description;

    @Embedded
    private Price price;

    @ElementCollection
    @CollectionTable(name = "item_pictures", joinColumns = @JoinColumn(name = "item_id"))
    @Column(name = "url")
    private List<String> pictures;

    @ElementCollection
    @CollectionTable(name = "item_attributes", joinColumns = @JoinColumn(name = "item_id"))
    private List<Attribute> attributes;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "seller_id")
    private Seller seller;

    @Embedded
    private Shipping shipping;

    @Embedded
    private Stock stock;

    @ElementCollection
    @CollectionTable(name = "item_categories", joinColumns = @JoinColumn(name = "item_id"))
    @Column(name = "category")
    private List<String> categories;

    @Embedded
    private ReviewSummary reviews;
}
