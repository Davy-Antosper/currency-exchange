package com.currency.exchange.web.mapper;

import com.currency.exchange.domain.model.Pays;
import com.currency.exchange.web.dto.PaysResponse;
import org.springframework.stereotype.Component;

@Component
public class PaysMapper {
    public PaysResponse toResponse(Pays pays) {
        return new PaysResponse(
                pays.getCode(),
                pays.getNom(),
                pays.getDevise(),
                null // région non disponible dans le domaine
        );
    }
}