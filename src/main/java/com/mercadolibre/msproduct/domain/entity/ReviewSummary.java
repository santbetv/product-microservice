package com.mercadolibre.msproduct.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
public class ReviewSummary {

    private Double averageRating;
    private Integer totalReviews;

    @ElementCollection
    @CollectionTable(name = "item_top_comments", joinColumns = @JoinColumn(name = "item_id"))
    @Column(name = "comment")
    private List<String> topComments;
}
