package com.currency.exchange.application.service.historique;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TauxStatistiques {
    private String codePays;
    private LocalDate debut;
    private LocalDate fin;
    private BigDecimal tauxMinimum;
    private BigDecimal tauxMaximum;
    private BigDecimal tauxMoyen;
    private BigDecimal premierTaux;
    private BigDecimal dernierTaux;
    private BigDecimal evolution;
    private BigDecimal pourcentageEvolution;
    private List<PointTaux> points; // pour le graphique

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PointTaux {
        private LocalDate date;
        private BigDecimal valeur;
    }
}