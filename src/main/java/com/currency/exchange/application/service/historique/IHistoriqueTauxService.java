package com.currency.exchange.application.service.historique;

import java.time.LocalDate;

public interface IHistoriqueTauxService {
    void sauvegarderPeriodiqueAutomatique();
    TauxStatistiques calculerStatistiques(String codePays, LocalDate debut, LocalDate fin);
    byte[] exporterCSV(String codePays, LocalDate debut, LocalDate fin);
}
