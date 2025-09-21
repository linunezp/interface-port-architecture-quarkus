package application.service;

import application.dto.HealthResponse;
import application.dto.HealthStatus;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ApplicationScoped
public class HealthCheckService {

    @Inject
    DataSource dataSource;

    public HealthResponse getApplicationHealth() {
        Map<String, HealthStatus> checks = new HashMap<>();
        
        // Check application status
        checks.put("application", new HealthStatus("UP", "Application is running"));
        
        // Check database connectivity
        HealthStatus dbStatus = checkDatabaseConnectivity();
        checks.put("database", dbStatus);
        
        // Determine overall status
        String overallStatus = checks.values().stream()
                .allMatch(check -> "UP".equals(check.status())) ? "UP" : "DOWN";
        
        return new HealthResponse(
                overallStatus,
                LocalDateTime.now(),
                "1.0.0-SNAPSHOT",
                checks
        );
    }

    private HealthStatus checkDatabaseConnectivity() {
        try (Connection connection = dataSource.getConnection()) {
            if (connection != null && !connection.isClosed()) {
                // Test a simple query
                try (var statement = connection.createStatement()) {
                    statement.execute("SELECT 1");
                    return new HealthStatus("UP", "Database connection is healthy");
                }
            } else {
                return new HealthStatus("DOWN", "Database connection is closed");
            }
        } catch (SQLException e) {
            return new HealthStatus("DOWN", "Database connection failed: " + e.getMessage());
        }
    }
}