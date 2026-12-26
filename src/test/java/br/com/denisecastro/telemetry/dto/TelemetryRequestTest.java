package br.com.denisecastro.telemetry.dto;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TelemetryRequestTest {

    private static ValidatorFactory factory;
    private static Validator validator;

    @BeforeAll
    static void setUp() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void tearDown() {
        factory.close();
    }

    @Test
    void shouldAcceptValidTelemetry() {
        // Arrange
        var request = new TelemetryRequest("ABC1D23", 100);

        // Act
        var violations = validator.validate(request);

        // Assert
        assertTrue(violations.isEmpty());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void shouldRejectInvalidPlate(String plate) {
        // Arrange
        var request = new TelemetryRequest(plate, 100);

        // Act
        var violations = validator.validate(request);

        // Assert
        assertEquals(1, violations.size());

        var violation = violations.iterator().next();

        assertEquals("plate", violation.getPropertyPath().toString());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(ints = {-1, -10, -100})
    void shouldRejectInvalidSpeed(Integer speed) {
        // Arrange
        var request = new TelemetryRequest("ABC1D23", speed);

        // Act
        var violations = validator.validate(request);

        // Assert
        assertEquals(1, violations.size());

        var violation = violations.iterator().next();

        assertEquals("speed", violation.getPropertyPath().toString());
    }

    @Test
    void shouldAcceptZeroSpeed() {
        // Arrange
        var request = new TelemetryRequest("ABC1D23", 0);

        // Act
        var violations = validator.validate(request);

        // Assert
        assertTrue(violations.isEmpty());
    }
}