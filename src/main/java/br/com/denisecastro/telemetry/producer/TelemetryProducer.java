package br.com.denisecastro.telemetry.producer;

import br.com.denisecastro.telemetry.dto.TelemetryRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;
import org.springframework.kafka.support.SendResult;

@Component
public class TelemetryProducer {

    private final KafkaTemplate<String, TelemetryRequest> kafkaTemplate;
    private final String topic;

    public TelemetryProducer(
            KafkaTemplate<String, TelemetryRequest> kafkaTemplate,
            @Value("${app.kafka.topic}") String topic
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public CompletableFuture<SendResult<String, TelemetryRequest>> publish(
            TelemetryRequest request
    ) {
        return kafkaTemplate.send(
                topic,
                request.plate(),
                request
        );
    }
}