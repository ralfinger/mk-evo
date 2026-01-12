package com.gft.ai;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class LengthControllerTest {

    private final LengthController controller = new LengthController();

    @Test
    void convertsCmToInches() {
        ResponseEntity<BigDecimal> resp = controller.cmToInches(new BigDecimal("2.54"));
        assertNotNull(resp.getBody());
        assertEquals(0, new BigDecimal("1").compareTo(resp.getBody()));
    }

    @Test
    void convertsCmToInchesDecimal() {
        ResponseEntity<BigDecimal> resp = controller.cmToInches(new BigDecimal("5.08"));
        assertNotNull(resp.getBody());
        assertEquals(0, new BigDecimal("2").compareTo(resp.getBody()));
    }

    @Test
    void convertsInchesToCm() {
        ResponseEntity<BigDecimal> resp = controller.inchesToCm(new BigDecimal("1"));
        assertNotNull(resp.getBody());
        assertEquals(0, new BigDecimal("2.54").compareTo(resp.getBody()));
    }

    @Test
    void convertsInchesToCmDecimal() {
        ResponseEntity<BigDecimal> resp = controller.inchesToCm(new BigDecimal("2"));
        assertNotNull(resp.getBody());
        assertEquals(0, new BigDecimal("5.08").compareTo(resp.getBody()));
    }
}
