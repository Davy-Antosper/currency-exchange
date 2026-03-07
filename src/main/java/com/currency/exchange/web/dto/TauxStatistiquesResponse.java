package com.currency.exchange.web.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TauxStatistiquesResponse {
    private String codePays;
    private LocalDate debut;
    private LocalDate fin;
    private BigDecimal tauxMinimum;
    private BigDecimal tauxMaximum;
    private BigDecimal tauxMoyen;
    private BigDecimal evolution;
    private BigDecimal pourcentageEvolution;
    private List<PointTaux> points;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PointTaux {
        private LocalDate date;
        private BigDecimal valeur;
    }
}