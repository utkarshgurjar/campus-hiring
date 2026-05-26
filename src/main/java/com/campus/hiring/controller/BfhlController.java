package com.campus.hiring.controller;

import com.campus.hiring.dto.request.BfhlRequest;
import com.campus.hiring.dto.response.BfhlResponse;
import com.campus.hiring.service.BfhlService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/bfhl")
@CrossOrigin(origins = "*")
@Tag(name = "BFHL Controller", description = "Endpoints for processing campus hiring arrays and returning user credentials and operation codes.")
public class BfhlController {

    private final BfhlService bfhlService;

    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }

    @PostMapping
    @Operation(
            summary = "Process and categorize request array data",
            description = "Accepts a list of strings, segregates odd numbers, even numbers, alphabetical characters, and special characters. Calculates sum of numbers, and creates a customized alternating-case reversed alphabetical concat string."
    )
    @ApiResponse(responseCode = "200", description = "Array processed successfully",
            content = @Content(schema = @Schema(implementation = BfhlResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid payload or formatting errors",
            content = @Content(schema = @Schema(implementation = com.campus.hiring.dto.response.ErrorResponse.class)))
    public ResponseEntity<BfhlResponse> processArray(@Valid @RequestBody BfhlRequest request) {
        BfhlResponse response = bfhlService.processInput(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(
            summary = "Retrieve operation code",
            description = "Returns the standard operation code configured for the campus assignment."
    )
    @ApiResponse(responseCode = "200", description = "Operation code retrieved successfully",
            content = @Content(schema = @Schema(example = "{\"operation_code\":1}")))
    public ResponseEntity<Map<String, Object>> getOperationCode() {
        return ResponseEntity.ok(Map.of("operation_code", 1));
    }
}
