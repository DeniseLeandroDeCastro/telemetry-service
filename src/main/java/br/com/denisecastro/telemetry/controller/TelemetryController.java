package br.com.denisecastro.telemetry.controller;

import br.com.denisecastro.telemetry.dto.TelemetryRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/telemetry")
public class TelemetryController {

    @PostMapping
    public ResponseEntity<Void> receive(
            @Valid @RequestBody TelemetryRequest request
    ) {
        return ResponseEntity.ok().build();
    }
}