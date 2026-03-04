package com.currency.exchange.infrastructure.data.loader;

import com.currency.exchange.application.port.output.data.CountryLoaderPort;
import com.currency.exchange.infrastructure.data.dto.PaysJson;
import com.currency.exchange.infrastructure.exception.PaysDataAccessException;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.List;

public class CountryLoaderData implements CountryLoaderPort {

    private static final Logger log = LoggerFactory.getLogger(CountryLoaderData.class);

    @Override
    public List<PaysJson> chargerTousLesPays() {
        List<PaysJson> paysJsons;
        try {
        String path="./pays.json";
            log.info("Chargement du fichier {}",path);
            Gson gson = new Gson();
        Reader reader = new FileReader(path);
            Type listType = new TypeToken<List<PaysJson>>(){}.getType();
             paysJsons = gson.fromJson(reader, listType);
        log.info("Chargement reussi: {} pays trouve",paysJsons.size());
        } catch (FileNotFoundException e) {
            log.error("Fichier pays.json introuvable", e);
            throw new PaysDataAccessException("Fichier des pays introuvable");
        }catch (Exception e){
            log.error("Erreur inattendue lors du chargement du fichier", e);
            throw new PaysDataAccessException("Fichier des pays introuvable");
        }

        return  paysJsons;
    }
}
