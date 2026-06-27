package com.internance.search.domain.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "stocks", indexes = {
    @Index(name = "idx_stock_name", columnList = "name_kor")
})
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ticker", nullable = false, unique = true, length = 20)
    private String ticker;

    @Column(name = "name_kor", nullable = false, length = 100)
    private String nameKor;

    @Column(name = "name_eng", length = 100)
    private String nameEng;

    @Column(name = "market_type", length = 20)
    private String marketType;

    @Column(name = "is_active", nullable = false)
    private boolean isActive;


}