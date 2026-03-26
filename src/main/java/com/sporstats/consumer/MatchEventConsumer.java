package com.sporstats.consumer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import com.sporstats.model.MatchEvent;

@Slf4j
@Component
public class MatchEventConsumer {

    // O Spring gerencia a conexão, o grupo e o commit do offset automaticamente
    @KafkaListener(topics = "match-events", groupId = "sports-stats-group")
    public void consume(MatchEvent event) {
        log.info("=== NOTIFICAÇÃO EM TEMPO REAL ===");
        log.info("Jogo: {} | Evento: {} | Jogador: {} | Minuto: {}'",
                event.getMatchId(), event.getType(), event.getPlayer(), event.getMinute());
        log.info("Descrição: {}", event.getDescription());
        log.info("=================================");
    }
}