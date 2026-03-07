package com.currency.exchange.web.controller;

import com.currency.exchange.application.service.historique.IHistoriqueTauxService;
import com.currency.exchange.application.service.historique.TauxStatistiques;
import com.currency.exchange.application.service.pays.IPays;
import com.currency.exchange.application.service.taux.ITaux;
import com.currency.exchange.domain.model.Pays;
import com.currency.exchange.domain.model.TauxOfficiel;
import com.currency.exchange.web.dto.TauxParPaysResponse;
import com.currency.exchange.web.dto.TauxResponse;
import com.currency.exchange.web.dto.TauxStatistiquesResponse;
import com.currency.exchange.web.mapper.TauxMapper;
import com.currency.exchange.web.mapper.TauxStatistiquesMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/taux")
@RequiredArgsConstructor
public class TauxController {

    private final ITaux tauxService;
    private final IHistoriqueTauxService historiqueTauxService;
    private final IPays paysService;
    private final TauxMapper tauxMapper;
    private final TauxStatistiquesMapper statistiquesMapper;

    @GetMapping
    public List<TauxParPaysResponse> getAllTauxActuels() {
        List<Pays> tousLesPays = paysService.obtenirTousLesPays();
        Map<String, TauxOfficiel> tauxParDevise = tauxService.obtenirToutlesTauxActuels();
        return tousLesPays.stream()
                .map(pays -> {
                    TauxOfficiel taux = tauxParDevise.get(pays.getDevise());
                    return new TauxParPaysResponse(
                            pays.getCode(),
                            pays.getNom(),
                            pays.getDevise(),
                            taux != null ? taux.getTauxEchange() : null,
                            taux != null ? taux.getDate() : null
                    );
                })
                .collect(Collectors.toList());
    }

    @GetMapping("/{codePays}")
    public TauxResponse getTauxActuel(@PathVariable String codePays) {
        TauxOfficiel taux = tauxService.obtenirTauxActuel(codePays);
        Pays pays = paysService.obtenirPaysParCode(codePays);
        return tauxMapper.toResponse(taux, pays);
    }

    @GetMapping("/historique/{codePays}")
    public TauxStatistiquesResponse getStatistiques(
            @PathVariable String codePays,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        TauxStatistiques stats = historiqueTauxService.calculerStatistiques(codePays, debut, fin);
        return statistiquesMapper.toResponse(stats);
    }

    @GetMapping("/export/{codePays}")
    public ResponseEntity<byte[]> exportCSV(
            @PathVariable String codePays,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        byte[] csv = historiqueTauxService.exporterCSV(codePays, debut, fin);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_PLAIN);
        headers.setContentDispositionFormData("attachment", "taux_" + codePays + "_" + debut + "_" + fin + ".csv");
        return ResponseEntity.ok().headers(headers).body(csv);
    }
}