package com.currency.exchange.application.service.pays;

import com.currency.exchange.domain.model.Pays;

import java.util.List;

public interface IPays {
    public List<Pays> obtenirPaysParRegion(String region);
    List<Pays> obtenirTousLesPays();

    Pays obtenirPaysParCode(String code);

    List<Pays> obtenirPaysParDevise(String devise);

    List<Pays> rechercherPaysParNom(String motCle);
}
