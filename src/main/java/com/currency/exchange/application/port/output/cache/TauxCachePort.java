package com.currency.exchange.application.port.output.cache;

import com.currency.exchange.domain.model.TauxOfficiel;

import java.util.List;
import java.util.Map;

public interface TauxCachePort {
    TauxOfficiel obtenirTaux(String codePays);
    Map<String, TauxOfficiel> obtenirToutlesTaux();
    Map<String, TauxOfficiel> sauvegarderToutlesTaux(Map<String, TauxOfficiel> taux);

}
