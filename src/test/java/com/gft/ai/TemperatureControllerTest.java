package com.gft.ai;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import org.springframework.http.ResponseEntity;

class TemperatureControllerTest {

    private final TemperatureController controller = new TemperatureController();

    @Test
    void convertsIntegerValues() {
        ResponseEntity<BigDecimal> resp = controller.celsiusToFahrenheit(new BigDecimal("100"));
        assertNotNull(resp.getBody());
        assertEquals(0, new BigDecimal("212").compareTo(resp.getBody()));
    }

    @Test
    void convertsNegativeValue() {
        ResponseEntity<BigDecimal> resp = controller.celsiusToFahrenheit(new BigDecimal("-40"));
        assertEquals(0, new BigDecimal("-40").compareTo(resp.getBody()));
    }

    @Test
    void convertsDecimalValue() {
        ResponseEntity<BigDecimal> resp = controller.celsiusToFahrenheit(new BigDecimal("36.6"));
        assertEquals(0, new BigDecimal("97.88").compareTo(resp.getBody()));
    }

    @Test
    void convertsFahrenheitToCelsiusIntegerValues() {
        ResponseEntity<BigDecimal> resp = controller.fahrenheitToCelsius(new BigDecimal("212"));
        assertNotNull(resp.getBody());
        assertEquals(0, new BigDecimal("100").compareTo(resp.getBody()));
    }

    @Test
    void convertsFahrenheitToCelsiusNegativeValue() {
        ResponseEntity<BigDecimal> resp = controller.fahrenheitToCelsius(new BigDecimal("-40"));
        assertEquals(0, new BigDecimal("-40").compareTo(resp.getBody()));
    }

    @Test
    void convertsFahrenheitToCelsiusDecimalValue() {
        ResponseEntity<BigDecimal> resp = controller.fahrenheitToCelsius(new BigDecimal("98.6"));
        assertEquals(0, new BigDecimal("37").compareTo(resp.getBody()));
    }
}