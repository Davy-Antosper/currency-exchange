package com.currency.exchange.web.controller;

import com.currency.exchange.application.service.pays.IPays;
import com.currency.exchange.domain.model.Pays;
import com.currency.exchange.web.dto.PaysResponse;
import com.currency.exchange.web.mapper.PaysMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/pays")
@RequiredArgsConstructor
public class PaysController {

    private final IPays paysService;
    private final PaysMapper paysMapper;

    @GetMapping
    public List<PaysResponse> getAllPays() {
        log.info("Appel à getAllPays()");
        return paysService.obtenirTousLesPays().stream()
                .map(paysMapper::toResponse)
                .toList();
    }

    @GetMapping("/{code}")
    public PaysResponse getPaysByCode(@PathVariable String code) {
        Pays pays = paysService.obtenirPaysParCode(code);
        return paysMapper.toResponse(pays);
    }

    @GetMapping("/devise/{devise}")
    public List<PaysResponse> getPaysByDevise(@PathVariable String devise) {
        return paysService.obtenirPaysParDevise(devise).stream()
                .map(paysMapper::toResponse)
                .toList();
    }

    @GetMapping("/region/{region}")
    public List<PaysResponse> getPaysByRegion(@PathVariable String region) {
        return paysService.obtenirPaysParRegion(region).stream()
                .map(paysMapper::toResponse)
                .toList();
    }
}