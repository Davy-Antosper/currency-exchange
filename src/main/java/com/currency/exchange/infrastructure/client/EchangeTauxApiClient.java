package com.currency.exchange.infrastructure.client;

import com.currency.exchange.application.port.output.external.TauxOfficielApiPort;
import com.currency.exchange.domain.model.TauxOfficiel;
import com.currency.exchange.infrastructure.client.dto.EchangeTauxResponse;
import com.currency.exchange.infrastructure.exception.TauxApiException;
import com.google.gson.Gson;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class EchangeTauxApiClient implements TauxOfficielApiPort {

    private final RestTemplate restTemplate;

    @Value("${api.exchangerate.url}")
    private String apiUrl;

    @Override
    public Map<String, TauxOfficiel> ObtenirToutlesTaux() {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl))  // utilise l'URL injectée
                .header("accept", "application/json")
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                Gson gson = new Gson();
                EchangeTauxResponse responseObj = gson.fromJson(response.body(), EchangeTauxResponse.class);

                if (!"success".equals(responseObj.getResult())) {
                    log.error("Réponse API indique un échec : {}", responseObj.getResult());
                    throw new TauxApiException("L'API a retourné un échec");
                }

                if (responseObj.getConversion_rates() == null) {
                    log.error("Réponse API invalide : pas de taux");
                    throw new TauxApiException("Réponse API invalide : champ 'conversion_rates' manquant");
                }

                Map<String, TauxOfficiel> resultat = new HashMap<>();
                for (Map.Entry<String, BigDecimal> entry : responseObj.getConversion_rates().entrySet()) {
                    String devise = entry.getKey();
                    BigDecimal valeur = entry.getValue();
                    TauxOfficiel taux = new TauxOfficiel(devise, valeur, LocalDate.now());
                    resultat.put(devise, taux);
                }
                return resultat;
            } else {
                log.error("Erreur API, code HTTP : {}", response.statusCode());
                throw new TauxApiException("Erreur API, code : " + response.statusCode());
            }
        } catch (Exception e) {
            log.error("Erreur lors de l'appel API : {}", e.getMessage());
            throw new TauxApiException("Impossible de contacter l'API");
        }
    }
}