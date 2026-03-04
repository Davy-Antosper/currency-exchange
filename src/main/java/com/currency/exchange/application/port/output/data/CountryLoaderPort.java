package com.currency.exchange.application.port.output.data;

import com.currency.exchange.infrastructure.data.dto.PaysJson;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface CountryLoaderPort {
    List<PaysJson> chargerTousLesPays();
}
