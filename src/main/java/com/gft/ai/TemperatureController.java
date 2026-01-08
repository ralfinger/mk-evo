package com.gft.ai;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

@Tag(name = "Temperature", description = "Temperature conversion endpoints")
@RestController
public class TemperatureController {

    private static final MathContext MC = new MathContext(10, RoundingMode.HALF_UP);

    @Operation(summary = "Convert Celsius to Fahrenheit", description = "Converts a temperature value from Celsius to Fahrenheit using BigDecimal precision")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Successfully converted to Fahrenheit",
                    content = @Content(mediaType = "text/plain",
                            schema = @Schema(type = "string", format = "decimal", example = "212")
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Missing or invalid celsius parameter",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(type = "object", description = "Error response", example = "{\"error\":\"Missing required parameter 'celsius'\"}")
                    )
            )
    })
    @GetMapping("/api/celsius-to-fahrenheit")
    public ResponseEntity<BigDecimal> celsiusToFahrenheit(@Parameter(description = "Temperature in degrees Celsius", required = true,
                                                                   schema = @Schema(type = "number", format = "decimal", example = "36.6"))
                                                           @RequestParam(value = "celsius", required = true) final BigDecimal celsius) {
        // Fahrenheit = Celsius * 9/5 + 32
        final BigDecimal nine = new BigDecimal("9");
        final BigDecimal five = new BigDecimal("5");
        final BigDecimal thirtyTwo = new BigDecimal("32");

        final BigDecimal fahrenheit = celsius.multiply(nine, MC)
                .divide(five, MC)
                .add(thirtyTwo, MC)
                .stripTrailingZeros();

        return ResponseEntity.ok(fahrenheit);
    }
}