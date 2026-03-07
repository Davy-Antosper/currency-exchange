package com.currency.exchange.web.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
public class TauxParPaysResponse {
    private String code;
    private String nom;
    private String devise;
    private BigDecimal bigDecimal;
    private LocalDate localDate;

}
