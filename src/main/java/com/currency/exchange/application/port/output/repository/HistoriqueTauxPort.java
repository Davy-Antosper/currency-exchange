package com.currency.exchange.application.port.output.repository;

import com.currency.exchange.domain.model.TauxOfficiel;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface HistoriqueTauxPort {
    void sauvegarder(TauxOfficiel taux, String codePays);
    List<TauxOfficiel> recupererParPaysEtPeriode(String codePays, LocalDate debut, LocalDate fin);
    Map<String, TauxOfficiel> recupererTousParDate(LocalDate date);
    TauxOfficiel recupererParDateParPays(String codePays,LocalDate date);
    Map<LocalDate,TauxOfficiel> recupererTousTauxPourPays(String codePays);
}
