package br.com.denisecastro.telemetry.controller;

import br.com.denisecastro.telemetry.dto.TelemetryRequest;
import br.com.denisecastro.telemetry.producer.TelemetryProducer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.concurrent.CompletableFuture;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.asyncDispatch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TelemetryController.class)
class TelemetryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TelemetryProducer producer;

    @Test
    void shouldAcceptValidTelemetry() throws Exception {
        // Arrange
        var request = """
                {
                    "plate": "ABC1D23",
                    "speed": 100
                }
                """;

        var telemetry = new TelemetryRequest("ABC1D23", 100);

        when(producer.publish(telemetry))
                .thenReturn(CompletableFuture.completedFuture(null));

        // Act
        var result = mockMvc.perform(post("/telemetry")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(request().asyncStarted())
                .andReturn();

        // Assert
        mockMvc.perform(asyncDispatch(result))
                .andExpect(status().isOk())
                .andExpect(content().string(""));

        verify(producer, times(1)).publish(telemetry);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "{\"plate\": \"\", \"speed\": 100}",
            "{\"plate\": \"   \", \"speed\": 100}",
            "{\"speed\": 100}",
            "{\"plate\": \"ABC1D23\", \"speed\": -10}",
            "{\"plate\": \"ABC1D23\"}"
    })
    void shouldRejectInvalidTelemetry(String request) throws Exception {
        // Act & Assert
        mockMvc.perform(post("/telemetry")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(producer);
    }

    @Test
    void shouldAcceptZeroSpeed() throws Exception {
        // Arrange
        var request = """
                {
                    "plate": "ABC1D23",
                    "speed": 0
                }
                """;

        var telemetry = new TelemetryRequest("ABC1D23", 0);

        when(producer.publish(telemetry))
                .thenReturn(CompletableFuture.completedFuture(null));

        // Act
        var result = mockMvc.perform(post("/telemetry")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(request().asyncStarted())
                .andReturn();

        // Assert
        mockMvc.perform(asyncDispatch(result))
                .andExpect(status().isOk())
                .andExpect(content().string(""));

        verify(producer, times(1)).publish(telemetry);
    }

    @Test
    void shouldRejectMalformedJson() throws Exception {
        // Arrange
        var request = """
                {
                    "plate": "ABC1D23",
                    "speed": 100
                """;

        // Act & Assert
        mockMvc.perform(post("/telemetry")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(producer);
    }
}