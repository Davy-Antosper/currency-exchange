package com.currency.exchange.infrastructure.client;

import com.currency.exchange.application.port.output.external.TauxOfficielApiPort;
import com.currency.exchange.domain.model.TauxOfficiel;
import com.currency.exchange.infrastructure.client.dto.EchangeTauxResponse;
import com.currency.exchange.infrastructure.exception.TauxApiException;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Slf4j
public class EchangeTauxApiClient implements TauxOfficielApiPort {
    @Override
    public Map<String, TauxOfficiel> ObtenirToutlesTaux() {
        var client = HttpClient.newHttpClient();
        var request = HttpRequest.newBuilder(URI.create("https://v6.exchangerate-api.com/v6/8fe4dd9939ee85360e069fdb/latest/USD"))
                .header("accept","application/json")
                .build();

        try {
            var response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
            } else {
                log.error("Erreur API: {}", response.statusCode());
                throw new TauxApiException("Erreur API");
            }
        } catch (Exception e) {
            log.error("Erreur lors de l'appel API", e);
            throw new TauxApiException("Impossible de contacter l'API", e);
        }
        Map<String, TauxOfficiel> resultat = new HashMap<>();
        for (Map.Entry<String, BigDecimal> entry : responseObj.getRates().entrySet()) {
            String devise = entry.getKey();
            BigDecimal valeur = entry.getValue();
            TauxOfficiel taux = new TauxOfficiel(devise, valeur, LocalDate.now());
            resultat.put(devise, taux);
        }
        return resultat;
    }
}
