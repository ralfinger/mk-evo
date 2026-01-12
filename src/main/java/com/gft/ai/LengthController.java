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

@Tag(name = "Length", description = "Length conversion endpoints")
@RestController
public class LengthController {

    private static final MathContext MC = new MathContext(10, RoundingMode.HALF_UP);
    private static final BigDecimal CM_PER_INCH = new BigDecimal("2.54");

    /**
     * Converts a length value from Centimeters to Inches.
     * Uses BigDecimal for precision and returns the result as a ResponseEntity.
     * Formula: Inches = Centimeters / 2.54
     */
    @Operation(summary = "Convert Centimeters to Inches", description = "Converts a length value from Centimeters to Inches using BigDecimal precision")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Successfully converted to Inches",
                    content = @Content(mediaType = "text/plain",
                            schema = @Schema(type = "string", format = "decimal", example = "10")
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Missing or invalid cm parameter",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(type = "object", description = "Error response", example = "{\"error\":\"Missing required parameter 'cm'\"}")
                    )
            )
    })
    @GetMapping("/api/cm-to-inches")
    public ResponseEntity<BigDecimal> cmToInches(@Parameter(description = "Length in Centimeters", required = true,
                                                                   schema = @Schema(type = "number", format = "decimal", example = "25.4"))
                                                           @RequestParam(value = "cm", required = true) final BigDecimal cm) {
        // Inches = cm / 2.54
        final BigDecimal inches = cm.divide(CM_PER_INCH, MC)
                .stripTrailingZeros();

        return ResponseEntity.ok(inches);
    }

    /**
     * Converts a length value from Inches to Centimeters.
     * Uses BigDecimal for precision and returns the result as a ResponseEntity.
     * Formula: Centimeters = Inches * 2.54
     */
    @Operation(summary = "Convert Inches to Centimeters", description = "Converts a length value from Inches to Centimeters using BigDecimal precision")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Successfully converted to Centimeters",
                    content = @Content(mediaType = "text/plain",
                            schema = @Schema(type = "string", format = "decimal", example = "25.4")
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Missing or invalid inches parameter",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(type = "object", description = "Error response", example = "{\"error\":\"Missing required parameter 'inches'\"}")
                    )
            )
    })
    @GetMapping("/api/inches-to-cm")
    public ResponseEntity<BigDecimal> inchesToCm(@Parameter(description = "Length in Inches", required = true,
                                                                   schema = @Schema(type = "number", format = "decimal", example = "10"))
                                                         @RequestParam(value = "inches", required = true) final BigDecimal inches) {
        // Centimeters = inches * 2.54
        final BigDecimal cm = inches.multiply(CM_PER_INCH, MC)
                .stripTrailingZeros();

        return ResponseEntity.ok(cm);
    }
}
