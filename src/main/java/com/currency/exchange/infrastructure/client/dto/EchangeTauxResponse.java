package com.currency.exchange.infrastructure.client.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Map;

@Data
public class EchangeTauxResponse {
    private String result;
    private String base_code;
    private Map<String, BigDecimal> conversion_rates;
}