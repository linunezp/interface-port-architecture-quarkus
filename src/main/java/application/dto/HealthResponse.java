package application.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;
import java.util.Map;

public record HealthResponse(
    @JsonProperty("status")
    String status,
    
    @JsonProperty("timestamp")
    LocalDateTime timestamp,
    
    @JsonProperty("version")
    String version,
    
    @JsonProperty("checks")
    Map<String, HealthStatus> checks
) {}