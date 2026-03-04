package com.currency.exchange.infrastructure.jpa.adapter;

import com.currency.exchange.application.port.output.repository.HistoriqueTauxPort;
import com.currency.exchange.domain.model.TauxOfficiel;
import com.currency.exchange.infrastructure.exception.PaysDataAccessException;
import com.currency.exchange.infrastructure.jpa.entity.HistoriqueTauxEntity;
import com.currency.exchange.infrastructure.jpa.repository.HistoriqueTauxRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Component
public class HistoriqueTauxAdapter implements HistoriqueTauxPort {
    private final HistoriqueTauxRepository historiqueTauxRepository;

    public HistoriqueTauxAdapter(HistoriqueTauxRepository historiqueTauxRepository) {
        this.historiqueTauxRepository = historiqueTauxRepository;
    }

    @Override
    public void sauvegarder(TauxOfficiel taux, String codePays) {
        log.info("Sauvegarde d'un nouveau taux pour le pays {} à la date {}", codePays, taux.getDate());
        HistoriqueTauxEntity historiqueTauxEntity = new HistoriqueTauxEntity(
                codePays,
                taux.getDevise(),
                taux.getTauxEchange(),
                taux.getDate(),
                LocalDateTime.now()
        );
        historiqueTauxRepository.save(historiqueTauxEntity);
    }

    @Override
    public List<TauxOfficiel> recupererParPaysEtPeriode(String codePays, LocalDate debut, LocalDate fin) {
        log.debug("Récupération des taux pour {} entre {} et {}", codePays, debut, fin);
        return historiqueTauxRepository.findByCodePaysAndDateBetween(codePays, debut, fin).stream()
                .map(t -> new TauxOfficiel(t.getDevise(), t.getTaux(), t.getDate()))
                .collect(Collectors.toList());
    }

    @Override
    public Map<String, TauxOfficiel> recupererTousParDate(LocalDate date) {
        log.info("Récupération de tous les taux officiels pour la date : {}", date);
        List<HistoriqueTauxEntity> tauxOfficiel = historiqueTauxRepository.findByDate(date);

        if (tauxOfficiel.isEmpty()) {
            log.warn("Aucun taux trouvé en base pour la date : {}", date);
        }

        Map<String, TauxOfficiel> tauxOfficielMap = new HashMap<>();
        for (HistoriqueTauxEntity t : tauxOfficiel) {
            tauxOfficielMap.put(t.getCodePays(), new TauxOfficiel(t.getDevise(), t.getTaux(), t.getDate()));
        }
        return tauxOfficielMap;
    }

    @Override
    public TauxOfficiel recupererParDateParPays(String codePays, LocalDate date) {
        log.debug("Recherche du taux spécifique pour {} au {}", codePays, date);
        return historiqueTauxRepository.findByCodePaysAndDate(codePays, date)
                .map(t -> new TauxOfficiel(t.getDevise(), t.getTaux(), t.getDate()))
                .orElseThrow(() -> {
                    log.error("Données introuvables pour le pays {} à la date {}", codePays, date);
                    return new PaysDataAccessException("Error while access data in postgresql");
                });
    }

    @Override
    public Map<LocalDate, TauxOfficiel> recupererTousTauxPourPays(String codePays) {
        log.info("Récupération de l'historique complet pour le pays : {}", codePays);
        List<HistoriqueTauxEntity> tauxOfficiel = historiqueTauxRepository.findByCodePays(codePays);

        Map<LocalDate, TauxOfficiel> tauxOfficielMap = new HashMap<>();
        for (HistoriqueTauxEntity t : tauxOfficiel) {
            tauxOfficielMap.put(t.getDate(), new TauxOfficiel(t.getDevise(), t.getTaux(), t.getDate()));
        }
        return tauxOfficielMap;
    }
}
