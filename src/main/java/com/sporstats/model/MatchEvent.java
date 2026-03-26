package com.sporstats.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MatchEvent {

    private String eventId;      // UUID único do evento
    private String matchId;      // ID da Partida (Será nossa KAFKA KEY)
    private String team;         // Time que gerou o evento (ex: "Brasil")
    private String player;       // Jogador envolvido
    private EventType type;      // Tipo do evento (Enum)
    private Integer minute;      // Minuto da partida
    private String description;  // Detalhes extras

    // Padrão de mercado: usar String ou Long para timestamp em eventos
    private String timestamp;
}
