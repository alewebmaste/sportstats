package com.sporstats.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.sporstats.model.MatchEvent;
import com.sporstats.producer.MatchEventProducer;

import java.util.UUID;

@RestController
@RequestMapping("/v1/matches")
@RequiredArgsConstructor // Cria o construtor para o Producer automaticamente
public class MatchController {

    private final MatchEventProducer eventProducer;

    @PostMapping("/{matchId}/events")
    public ResponseEntity<String> postEvent(@PathVariable String matchId, @RequestBody MatchEvent event) {
        // Garantindo que o evento tenha IDs e metadados mínimos
        event.setMatchId(matchId);
        event.setEventId(UUID.randomUUID().toString());

        eventProducer.sendEvent(event);

        return ResponseEntity.ok("Evento enviado com sucesso para a partida: " + matchId);
    }
}
