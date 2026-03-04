package com.currency.exchange.application.service.taux;

import com.currency.exchange.domain.model.TauxOfficiel;
import java.time.LocalDate;
import java.util.Map;

public interface ITaux {
    TauxOfficiel obtenirTauxActuel(String codePays);
    TauxOfficiel obtenirTauxHistorique(String codePays, LocalDate date);
    Map<String,TauxOfficiel> obtenirToutlesTauxActuels();
    Map<String,TauxOfficiel> obtenirToutlesTauxAuneCertaineDate(LocalDate date);
}
