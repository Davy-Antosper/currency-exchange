package com.currency.exchange.infrastructure.client.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Map;

@Data
public class EchangeTauxResponse {
    private String base;
    private String date;
    private Map<String, BigDecimal> rates;


}
