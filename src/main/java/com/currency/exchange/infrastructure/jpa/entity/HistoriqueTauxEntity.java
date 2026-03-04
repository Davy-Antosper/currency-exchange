package com.currency.exchange.infrastructure.jpa.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Table(name="historique")
@Entity
@NoArgsConstructor
@Data
public class HistoriqueTauxEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 3)
    private String codePays;

    @Column(nullable = false,length = 3)
    private String devise;

    @Column(nullable = false)
    private BigDecimal taux;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    public HistoriqueTauxEntity(String codePays, String devise, BigDecimal taux, LocalDate date, LocalDateTime timestamp) {
        this.codePays = codePays;
        this.devise = devise;
        this.taux = taux;
        this.date = date;
        this.timestamp = timestamp;
    }
}