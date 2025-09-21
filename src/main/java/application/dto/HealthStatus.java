package application.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record HealthStatus(
    @JsonProperty("status")
    String status,
    
    @JsonProperty("message")
    String message
) {}