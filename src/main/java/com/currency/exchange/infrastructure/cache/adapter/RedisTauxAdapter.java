package com.currency.exchange.infrastructure.cache.adapter;

import com.currency.exchange.application.port.output.cache.TauxCachePort;
import com.currency.exchange.domain.model.TauxOfficiel;

import java.util.Map;

public class RedisTauxAdapter implements TauxCachePort {
    @Override
    public TauxOfficiel obtenirTaux(String codePays) {
        return null;
    }

    @Override
    public Map<String, TauxOfficiel> obtenirToutlesTaux() {
        return Map.of();
    }

    @Override
    public Map<String, TauxOfficiel> sauvegarderToutlesTaux(Map<String, TauxOfficiel> taux) {
        return Map.of();
    }
}
