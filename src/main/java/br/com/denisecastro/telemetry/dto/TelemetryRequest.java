package br.com.denisecastro.telemetry.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record TelemetryRequest(

        @NotBlank(message = "A placa é obrigatória")
        String plate,

        @NotNull(message = "A velocidade é obrigatória")
        @PositiveOrZero(message = "A velocidade não pode ser negativa")
        Integer speed

) {}