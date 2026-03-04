package com.currency.exchange.application.service.pays;

import com.currency.exchange.application.port.output.data.CountryLoaderPort;
import com.currency.exchange.domain.model.Pays;
import com.currency.exchange.infrastructure.data.dto.PaysJson;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PaysService implements IPays{
    private final CountryLoaderPort countryLoaderPort;
    private static final Logger log = LoggerFactory.getLogger(PaysService.class);
    public PaysService(CountryLoaderPort countryLoaderPort) {
        this.countryLoaderPort = countryLoaderPort;
    }
    @Override
    public List<Pays> obtenirPaysParRegion(String region) {
        log.debug("Recherche des pays pour la région: {}", region);
        List<PaysJson> paysJsons = countryLoaderPort.chargerTousLesPays();
        log.debug("Liste brute chargée, chargement en cours...");
        List<Pays> pays = paysJsons.stream()
                .filter(pj -> pj.getRegion().equals(region))
                .map(pj -> new Pays(pj.getCode(), pj.getName(), pj.getCurrency()))
                .collect(Collectors.toList());
        log.info("{} pays trouvés pour la région {}", pays.size(), region);
        return pays;
    }

    @Override
    public List<Pays> obtenirTousLesPays() {
        log.debug("Recherche de Tous les pays" );
        List<Pays> pays = countryLoaderPort.chargerTousLesPays().stream()
                .map(pj -> new Pays(pj.getCode(), pj.getName(), pj.getCurrency()))
                .collect(Collectors.toList());
        log.info("{} pays trouvés ", pays.size());
        return pays;
    }

    @Override
    public Pays obtenirPaysParCode(String code) {
        log.debug("Recherche un pays par code {}",code );
        Pays pays = countryLoaderPort.chargerTousLesPays().stream()
                .filter(pj->pj.getCode().equals(code))
                .findFirst()
                .map(pj -> new Pays(pj.getCode(), pj.getName(), pj.getCurrency()))
                .orElseThrow(()->new RuntimeException("pays avec ce code "+code+" not found exception"));

        log.info("{}  trouvés ", pays.getNom());
        return  pays ;
    }

    @Override
    public List<Pays> obtenirPaysParDevise(String devise) {
        log.debug("Recherche des pays par devise {}",devise );

        List<Pays> pays = countryLoaderPort.chargerTousLesPays().stream()
                .filter(pj->pj.getCode().equals(devise))
                .map(pj -> new Pays(pj.getCode(), pj.getName(), pj.getCurrency()))
                .collect(Collectors.toList());
        log.info("{} pays trouvés ", pays.size());
        return pays;
    }

    @Override
    public List<Pays> rechercherPaysParNom(String motCle) {
        log.debug("Recherche un pays par mot cle {}",motCle );

        List<Pays> pays = countryLoaderPort.chargerTousLesPays().stream()
                .filter(pj->pj.getCode().equals(motCle))
                .map(pj -> new Pays(pj.getCode(), pj.getName(), pj.getCurrency()))
                .collect(Collectors.toList());
        log.info("{} pays trouvés ", pays.size());
        return pays;

    }
}
