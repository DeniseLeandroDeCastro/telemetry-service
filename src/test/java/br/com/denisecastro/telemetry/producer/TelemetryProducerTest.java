package br.com.denisecastro.telemetry.producer;

import br.com.denisecastro.telemetry.dto.TelemetryRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;

import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

import java.util.concurrent.CompletionException;
import org.apache.kafka.common.errors.TimeoutException;

import static org.junit.jupiter.api.Assertions.assertThrows;

class TelemetryProducerTest {

    private static final String TOPIC = "vehicle-telemetry";

    private KafkaTemplate<String, TelemetryRequest> kafkaTemplate;
    private TelemetryProducer producer;

    @BeforeEach
    @SuppressWarnings("unchecked")
    void setUp() {
        kafkaTemplate = mock(KafkaTemplate.class);
        producer = new TelemetryProducer(kafkaTemplate, TOPIC);
    }

    @Test
    void shouldPublishTelemetry() {
        TelemetryRequest request =
                new TelemetryRequest("ABC1D23", 100);

        CompletableFuture<SendResult<String, TelemetryRequest>> future =
                CompletableFuture.completedFuture(null);

        when(kafkaTemplate.send(TOPIC, request.plate(), request))
                .thenReturn(future);

        var result = producer.publish(request);

        verify(kafkaTemplate, times(1))
                .send(TOPIC, request.plate(), request);

        assertSame(future, result);
    }

    @Test
    void shouldPropagatePublishingFailure() {
        TelemetryRequest request =
                new TelemetryRequest("ABC1D23", 100);

        TimeoutException exception =
                new TimeoutException("Kafka unavailable");

        CompletableFuture<SendResult<String, TelemetryRequest>> future =
                CompletableFuture.failedFuture(exception);

        when(kafkaTemplate.send(TOPIC, request.plate(), request))
                .thenReturn(future);

        var result = producer.publish(request);

        CompletionException thrown = assertThrows(
                CompletionException.class,
                result::join
        );

        assertSame(exception, thrown.getCause());

        verify(kafkaTemplate, times(1))
                .send(TOPIC, request.plate(), request);
    }
}