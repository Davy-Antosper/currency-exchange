package com.currency.exchange.web.mapper;

import com.currency.exchange.application.service.historique.TauxStatistiques;
import com.currency.exchange.web.dto.TauxStatistiquesResponse;
import org.springframework.stereotype.Component;

@Component
public class TauxStatistiquesMapper {

    public TauxStatistiquesResponse toResponse(TauxStatistiques stats) {
        if (stats == null) return null;
        return new TauxStatistiquesResponse(
                stats.getCodePays(),
                stats.getDebut(),
                stats.getFin(),
                stats.getTauxMinimum(),
                stats.getTauxMaximum(),
                stats.getTauxMoyen(),
                stats.getEvolution(),
                stats.getPourcentageEvolution(),
                stats.getPoints().stream()
                        .map(p -> new TauxStatistiquesResponse.PointTaux(p.getDate(), p.getValeur()))
                        .toList()
        );
    }
}