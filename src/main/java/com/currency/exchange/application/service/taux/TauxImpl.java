package com.currency.exchange.application.service.taux;

import com.currency.exchange.application.port.output.cache.TauxCachePort;
import com.currency.exchange.application.port.output.external.TauxOfficielApiPort;
import com.currency.exchange.application.port.output.repository.HistoriqueTauxPort;
import com.currency.exchange.domain.model.TauxOfficiel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Map;

@Service
public class TauxImpl implements ITaux{
    private final HistoriqueTauxPort historiqueTauxPort;
    private final TauxCachePort tauxCachePort;
    private final TauxOfficielApiPort tauxOfficielApiPort;
    private static final Logger log = LoggerFactory.getLogger(TauxImpl.class);

    public TauxImpl(HistoriqueTauxPort historiqueTauxPort, TauxCachePort tauxCachePort, TauxOfficielApiPort tauxOfficielApiPort) {
        this.historiqueTauxPort=historiqueTauxPort;
        this.tauxCachePort=tauxCachePort;
        this.tauxOfficielApiPort = tauxOfficielApiPort;
    }

    @Override
    public TauxOfficiel obtenirTauxActuel(String codePays) {
        log.debug("Récupération du  taux actuel pour code pays {}",codePays);
        TauxOfficiel taux = tauxCachePort.obtenirTaux(codePays);
            if(taux!=null){
                log.info("Recuperation du taux reussi avec succees");
                return taux;
            }
        Map<String,TauxOfficiel> tauxOfficielList = tauxOfficielApiPort.ObtenirToutlesTaux();
        // Stocker dans le cache pour la prochaine fois
        tauxCachePort.sauvegarderToutlesTaux(tauxOfficielList);
        TauxOfficiel tauxApi = tauxOfficielList.get(codePays);

        if (tauxApi == null) {
            log.warn("Aucun taux trouvé pour le pays: {}", codePays);
        }

        return tauxApi;
    }

    @Override
    public TauxOfficiel obtenirTauxHistorique(String codePays, LocalDate date) {
        log.debug("Récupération du taux historique pour: {} à {}", codePays, date);

        TauxOfficiel tauxParDate = historiqueTauxPort.recupererParDateParPays(codePays,date);

        return tauxParDate;

    }

    @Override
    public Map<String, TauxOfficiel> obtenirToutlesTauxActuels() {
        log.info("Récupération de tous les taux actuels");

        Map<String, TauxOfficiel> taux = tauxCachePort.obtenirToutlesTaux();

        if (taux != null && !taux.isEmpty()) {
            log.debug("Taux trouvés dans le cache ({} entrées)", taux.size());
            return taux;
        }

        log.info("Cache vide, appel à l'API externe");
        taux = tauxOfficielApiPort.ObtenirToutlesTaux();

        // Stocker dans le cache pour la prochaine fois
        tauxCachePort.sauvegarderToutlesTaux(taux);

        return taux;
    }

    @Override
    public Map<String, TauxOfficiel> obtenirToutlesTauxAuneCertaineDate(LocalDate date) {
        log.info("Récupération de tous les taux pour la date: {}", date);
        //Si c'est aujourd'hui, utiliser le cache
        if (date.equals(LocalDate.now())) {
            return obtenirToutlesTauxActuels();
        }
        //Sinon, aller dans l'historique
        Map<String, TauxOfficiel> taux = historiqueTauxPort.recupererTousParDate(date);
        if (taux == null || taux.isEmpty()) {
            log.warn("Aucun taux trouvé pour la date: {}", date);
        }

        return taux;
    }

}
