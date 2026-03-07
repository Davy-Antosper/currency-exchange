package com.currency.exchange.application.service.historique;

import com.currency.exchange.application.port.output.data.CountryLoaderPort;
import com.currency.exchange.application.port.output.repository.HistoriqueTauxPort;
import com.currency.exchange.application.service.taux.ITaux;
import com.currency.exchange.domain.model.TauxOfficiel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class HistoriqueTauxService implements IHistoriqueTauxService{
    private final CountryLoaderPort countryLoaderPort;
    private final HistoriqueTauxPort historiqueTauxPort;
    private final ITaux tauxService;

    public HistoriqueTauxService(CountryLoaderPort countryLoaderPort, HistoriqueTauxPort historiqueTauxPort, ITaux tauxService) {
        this.countryLoaderPort = countryLoaderPort;
        this.historiqueTauxPort = historiqueTauxPort;
        this.tauxService = tauxService;
    }

    @Override
    @Scheduled(cron = "0 0 */6 * * *")
    public void sauvegarderPeriodiqueAutomatique() {
        log.info("Début de la sauvegarde périodique des taux dans l'historique");
        try {
            Map<String, TauxOfficiel> tauxActuels = tauxService.obtenirToutlesTauxActuels();
            if (tauxActuels == null || tauxActuels.isEmpty()) {
                log.warn("Aucun taux actuel disponible pour la sauvegarde");
                return;
            }
            int compteur = 0;
            for (Map.Entry<String, TauxOfficiel> entry : tauxActuels.entrySet()) {
                String codePays = entry.getKey();
                TauxOfficiel taux = entry.getValue();
                try {
                    historiqueTauxPort.sauvegarder(taux, codePays);
                    compteur++;
                } catch (Exception e) {
                    log.error("Erreur lors de la sauvegarde du pays {} : {}", codePays, e.getMessage());
                }
            }
            log.info("Sauvegarde périodique terminée : {} taux enregistrés", compteur);
        } catch (Exception e) {
            log.error("Erreur lors de la récupération des taux actuels : {}", e.getMessage());
        }
        }

    @Override
    public TauxStatistiques calculerStatistiques(String codePays, LocalDate debut, LocalDate fin) {
        log.info("Calcul des statistiques pour {} du {} au {}", codePays, debut, fin);

        List<TauxOfficiel> tauxList = historiqueTauxPort.recupererParPaysEtPeriode(codePays, debut, fin);

        if (tauxList.isEmpty()) {
            log.warn("Aucune donnée pour la période");
            return null;
        }

        BigDecimal min = tauxList.stream()
                .map(TauxOfficiel::getTauxEchange)
                .min(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);

        BigDecimal max = tauxList.stream()
                .map(TauxOfficiel::getTauxEchange)
                .max(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);

        BigDecimal somme = tauxList.stream()
                .map(TauxOfficiel::getTauxEchange)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal moyenne = somme.divide(BigDecimal.valueOf(tauxList.size()), BigDecimal.ROUND_HALF_UP);

        TauxOfficiel premier = tauxList.get(0);
        TauxOfficiel dernier = tauxList.get(tauxList.size() - 1);
        BigDecimal evolution = dernier.getTauxEchange().subtract(premier.getTauxEchange());
        BigDecimal pourcentage = evolution.multiply(BigDecimal.valueOf(100))
                .divide(premier.getTauxEchange(), BigDecimal.ROUND_HALF_UP);

        List<TauxStatistiques.PointTaux> points = tauxList.stream()
                .map(t -> new TauxStatistiques.PointTaux(t.getDate(), t.getTauxEchange()))
                .toList();

        return new TauxStatistiques(
                codePays, debut, fin,
                min, max, moyenne,
                premier.getTauxEchange(),
                dernier.getTauxEchange(),
                evolution, pourcentage,
                points
        );
    }

    @Override
    public byte[] exporterCSV(String codePays, LocalDate debut, LocalDate fin) {
        log.info("Export CSV pour {} du {} au {}", codePays, debut, fin);

        List<TauxOfficiel> tauxList = historiqueTauxPort.recupererParPaysEtPeriode(codePays, debut, fin);

        StringBuilder sb = new StringBuilder();
        sb.append("Date,Taux\n");

        for (TauxOfficiel t : tauxList) {
            sb.append(t.getDate()).append(",").append(t.getTauxEchange()).append("\n");
        }

        return sb.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }


}
