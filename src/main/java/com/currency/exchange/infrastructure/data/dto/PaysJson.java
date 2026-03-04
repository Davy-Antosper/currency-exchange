package com.currency.exchange.infrastructure.data.dto;

public class PaysJson {
    private String code;
    private String name;
    private String currency;
    private String region;

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCurrency() {
        return currency;
    }

    public String getRegion() {
        return region;
    }


    @Override
    public String toString() {
        return "PaysJsonClass{" +
                "code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", currency='" + currency + '\'' +
                ", region='" + region + '\'' +
                '}';
    }

}
