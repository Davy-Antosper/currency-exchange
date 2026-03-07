package com.currency.exchange.web.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TauxResponse {
    private String codePays;
    private String nomPays;
    private String devise;
    private BigDecimal taux;
    private LocalDate date;
}