package br.com.denisecastro.telemetry.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@WebMvcTest(TelemetryController.class)
class TelemetryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldAcceptValidTelemetry() throws Exception {
        // Arrange
        var request = """
                {
                    "plate": "ABC1D23",
                    "speed": 100
                }
                """;

        // Act & Assert
        mockMvc.perform(post("/telemetry")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isOk())
                .andExpect(content().string(""));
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

        // Act & Assert
        mockMvc.perform(post("/telemetry")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isOk())
                .andExpect(content().string(""));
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
    }
}