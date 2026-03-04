package com.currency.exchange.application.port.output.external;

import com.currency.exchange.domain.model.TauxOfficiel;

import java.util.Map;

public interface TauxOfficielApiPort {
    Map<String, TauxOfficiel> ObtenirToutlesTaux();

}
