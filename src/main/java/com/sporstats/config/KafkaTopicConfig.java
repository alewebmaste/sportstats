package com.sporstats.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic matchEventsTopic() {
        return TopicBuilder.name("match-events")
                .partitions(3) // Vamos usar 3 partições para simular paralelismo depois
                .replicas(1)   // Como só temos 1 broker no docker, a réplica deve ser 1
                .build();
    }
}