package com.currency.exchange.infrastructure.cache.adapter;

import com.currency.exchange.application.port.output.cache.TauxCachePort;
import com.currency.exchange.domain.model.TauxOfficiel;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class RedisTauxAdapter implements TauxCachePort {

    private final RedisTemplate<String, Object> redisTemplate;
    private static final String KEY = "taux:actuels";
    private static final long TTL_HOURS = 6;

    @Override
    public TauxOfficiel obtenirTaux(String codePays) {
        log.debug("Récupération du taux pour {} depuis Redis", codePays);
        Object value = redisTemplate.opsForHash().get(KEY, codePays);
        if (value == null) {
            return null;
        }
        return (TauxOfficiel) value;
    }

    @Override
    public Map<String, TauxOfficiel> obtenirToutlesTaux() {
        log.debug("Récupération de tous les taux depuis Redis");
        Map<Object, Object> entries = redisTemplate.opsForHash().entries(KEY);
        if (entries.isEmpty()) {
            return null;
        }
        return entries.entrySet().stream()
                .collect(Collectors.toMap(
                        e -> (String) e.getKey(),
                        e -> (TauxOfficiel) e.getValue()
                ));
    }

    @Override
    public void sauvegarderToutlesTaux(Map<String, TauxOfficiel> taux) {
        log.info("Sauvegarde de {} taux dans Redis avec TTL de {} heures", taux.size(), TTL_HOURS);
        redisTemplate.opsForHash().putAll(KEY, taux);
        redisTemplate.expire(KEY, Duration.ofHours(TTL_HOURS));
    }
}