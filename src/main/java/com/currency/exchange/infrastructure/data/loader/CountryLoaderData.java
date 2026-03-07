package com.currency.exchange.infrastructure.data.loader;

import com.currency.exchange.application.port.output.data.CountryLoaderPort;
import com.currency.exchange.infrastructure.data.dto.PaysJson;
import com.currency.exchange.infrastructure.exception.PaysDataAccessException;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.*;
import java.lang.reflect.Type;
import java.util.List;

@Component
public class CountryLoaderData implements CountryLoaderPort {

    private static final Logger log = LoggerFactory.getLogger(CountryLoaderData.class);

    @Override
    public List<PaysJson> chargerTousLesPays() {
        log.info("Chargement du fichier pays.json depuis les ressources");
        try (InputStream is = getClass().getResourceAsStream("/pays.json")) {
            if (is == null) {
                throw new FileNotFoundException("pays.json introuvable dans resources");
            }
            Reader reader = new InputStreamReader(is);
            Gson gson = new Gson();
            Type listType = new TypeToken<List<PaysJson>>(){}.getType();
            List<PaysJson> paysJsons = gson.fromJson(reader, listType);
            log.info("Chargement réussi : {} pays trouvés", paysJsons.size());
            return paysJsons;
        } catch (IOException e) {
            log.error("Erreur lors du chargement du fichier pays.json", e);
            throw new PaysDataAccessException("Erreur de lecture du fichier pays");
        }
    }
}