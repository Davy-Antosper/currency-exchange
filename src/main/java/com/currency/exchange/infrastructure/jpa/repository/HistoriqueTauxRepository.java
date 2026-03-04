package com.currency.exchange.infrastructure.jpa.repository;

import com.currency.exchange.infrastructure.jpa.entity.HistoriqueTauxEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface HistoriqueTauxRepository extends JpaRepository<HistoriqueTauxEntity,Long> {
    List<HistoriqueTauxEntity> findByCodePaysAndDateBetween(String codePays, LocalDate debut, LocalDate fin);
    List<HistoriqueTauxEntity> findByDate(LocalDate date);
    List<HistoriqueTauxEntity> findByCodePays(String codePays);
    Optional<HistoriqueTauxEntity> findByCodePaysAndDate(String codePays, LocalDate date);
}
