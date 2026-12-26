package br.com.denisecastro.telemetry.controller;

import br.com.denisecastro.telemetry.dto.TelemetryRequest;
import br.com.denisecastro.telemetry.producer.TelemetryProducer;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/telemetry")
public class TelemetryController {

    private final TelemetryProducer producer;

    public TelemetryController(TelemetryProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    public CompletableFuture<ResponseEntity<Void>> receive(
            @Valid @RequestBody TelemetryRequest request
    ) {
        return producer.publish(request)
                .thenApply(result -> ResponseEntity.ok().build());
    }
}