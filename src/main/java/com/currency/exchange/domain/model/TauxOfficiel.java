package com.currency.exchange.domain.model;

import com.currency.exchange.domain.exception.DateInvalideException;
import com.currency.exchange.domain.exception.DevisePaysInvalide;
import com.currency.exchange.domain.exception.TauxEchangeInvalideException;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TauxOfficiel {
    private String deviseFormat;
    private BigDecimal tauxEchange;
    private LocalDate  date;

    public TauxOfficiel(String deviseFormat, BigDecimal tauxEchange, LocalDate date) {
        if(deviseFormat == null || deviseFormat.length()!=3){
            throw  new DevisePaysInvalide("La devise doit etre egale a 3 et valide");
        }
        if(tauxEchange == null || tauxEchange.signum() == -1){
            throw  new TauxEchangeInvalideException("La devise doit etre egale a 3 et valide");
        }

        if (date == null || date != LocalDate.now()){
            throw new DateInvalideException("La date est invalide, verifier si elle est pas null ou une date futur");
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
