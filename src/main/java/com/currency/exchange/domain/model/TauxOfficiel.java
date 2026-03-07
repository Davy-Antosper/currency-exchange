package com.currency.exchange.domain.model;

import com.currency.exchange.domain.exception.DateInvalideException;
import com.currency.exchange.domain.exception.DevisePaysInvalide;
import com.currency.exchange.domain.exception.TauxEchangeInvalideException;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TauxOfficiel {
    private String deviseFormat;
    private BigDecimal tauxEchange;
    private LocalDate date;

    @JsonCreator
    public TauxOfficiel(
            @JsonProperty("deviseFormat") String deviseFormat,
            @JsonProperty("tauxEchange") BigDecimal tauxEchange,
            @JsonProperty("date") LocalDate date) {
        if(deviseFormat == null || deviseFormat.length() != 3){
            throw new DevisePaysInvalide("La devise doit être composée de 3 lettres majuscules");
        }
        if(tauxEchange == null || tauxEchange.signum() <= 0){
            throw new TauxEchangeInvalideException("Le taux doit être positif et non nul");
        }
        if (date == null){
            throw new DateInvalideException("La date ne peut pas être null");
        }
        if (date.isAfter(LocalDate.now())) {
            throw new DateInvalideException("La date ne peut pas être dans le futur");
        }
        this.deviseFormat = deviseFormat;
        this.tauxEchange = tauxEchange;
        this.date = date;
    }

    public String getDevise() {
        return deviseFormat;
    }

    public BigDecimal getTauxEchange() {
        return tauxEchange;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "TauxOfficiel{" +
                "devise=" + deviseFormat +
                ", valeur=" + tauxEchange +
                ", date=" + date +
                '}';
    }
}