package com.currency.exchange.web.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaysResponse {
    private String code;
    private String nom;
    private String devise;
    private String region;
}