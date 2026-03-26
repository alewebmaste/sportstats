# SportStats-Stream ⚽🏀

Projeto desenvolvido para fins de estudo (**Dev to Learn**) focado em arquitetura baseada em eventos (Event-Driven Architecture) utilizando **Spring Boot** e **Apache Kafka**.

O sistema simula o processamento de eventos esportivos (gols, cartões, início/fim de partida) em tempo real, garantindo a ordenação cronológica por partida através do uso de chaves (keys) no Kafka.

## 🚀 Tecnologias Utilizadas
- **Java 17**
- **Spring Boot 3.2.4**
- **Apache Kafka** (Modo KRaft)
- **Docker & Docker Compose**
- **Lombok**
- **Kafdrop** (Interface visual para o Kafka)

## 🏗️ Arquitetura do Projeto
O projeto demonstra o fluxo completo de uma mensagem:
1. **Producer**: Uma API REST recebe os dados do evento e os publica no tópico `match-events`.
2. **Kafka Key**: Utilizamos o `matchId` como chave da mensagem. Isso garante que todos os eventos de um mesmo jogo caiam na mesma partição e sejam processados na ordem correta.
3. **Consumer**: Um listener assíncrono que processa e exibe as notificações em tempo real.

## 🛠️ Como Executar

### 1. Subir a Infraestrutura (Kafka + Kafdrop)
Certifique-se de ter o Docker instalado e execute:
```bash
docker-compose up -d