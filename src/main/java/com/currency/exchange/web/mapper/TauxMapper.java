package com.currency.exchange.web.mapper;

import com.currency.exchange.domain.model.Pays;
import com.currency.exchange.domain.model.TauxOfficiel;
import com.currency.exchange.web.dto.TauxResponse;
import org.springframework.stereotype.Component;

@Component
public class TauxMapper {

    public TauxResponse toResponse(TauxOfficiel taux, Pays pays) {
        return new TauxResponse(
                pays.getCode(),
                pays.getNom(),
                pays.getDevise(),
                taux.getTauxEchange(),
                taux.getDate()
        );
    }
}