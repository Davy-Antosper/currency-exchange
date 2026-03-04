package com.currency.exchange.application.service.historique;

import com.currency.exchange.application.port.output.data.CountryLoaderPort;
import com.currency.exchange.application.port.output.repository.HistoriqueTauxPort;
import com.currency.exchange.infrastructure.jpa.adapter.HistoriqueTauxAdapter;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class HistoriqueTauxService implements IHistoriqueTauxService{
    private final CountryLoaderPort countryLoaderPort;
    private final HistoriqueTauxPort historiqueTauxPort;

    public HistoriqueTauxService(CountryLoaderPort countryLoaderPort, HistoriqueTauxPort historiqueTauxPort) {
        this.countryLoaderPort = countryLoaderPort;
        this.historiqueTauxPort = historiqueTauxPort;
    }

    @Scheduled
    @Override
    public void sauvegarderPeriodiqueAutomatique() {

    }

    @Override
    public TauxStatistiques calculerStatistiques(String codePays, LocalDate debut, LocalDate fin) {
        return null;
    }

    @Override
    public byte[] exporterCSV(String codePays, LocalDate debut, LocalDate fin) {
        return new byte[0];
    }


}
