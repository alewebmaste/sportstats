package com.sporstats.producer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import com.sporstats.model.MatchEvent;

@Slf4j
@Service
@RequiredArgsConstructor
public class MatchEventProducer {

    private final KafkaTemplate<String, MatchEvent> kafkaTemplate;
    private static final String TOPIC = "match-events";

    public void sendEvent(MatchEvent event) {
        // A chave (Key) é o matchId. Isso garante a ordem cronológica do jogo na partição.
        log.info("Publicando evento: {} - Partida: {}", event.getType(), event.getMatchId());

        kafkaTemplate.send(TOPIC, event.getMatchId(), event);
    }
}
