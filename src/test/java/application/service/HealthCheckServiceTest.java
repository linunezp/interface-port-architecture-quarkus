package application.service;

import application.dto.HealthResponse;
import application.dto.HealthStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HealthCheckServiceTest {

    @Mock
    private DataSource dataSource;

    @Mock
    private Connection connection;

    @Mock
    private Statement statement;

    @InjectMocks
    private HealthCheckService healthCheckService;

    @BeforeEach
    void setUp() {
        // Common setup if needed
    }

    @Test
    void getApplicationHealth_WhenDatabaseIsHealthy_ShouldReturnUpStatus() throws SQLException {
        // Given
        when(dataSource.getConnection()).thenReturn(connection);
        when(connection.isClosed()).thenReturn(false);
        when(connection.createStatement()).thenReturn(statement);
        when(statement.execute("SELECT 1")).thenReturn(true);

        // When
        HealthResponse response = healthCheckService.getApplicationHealth();

        // Then
        assertThat(response.status()).isEqualTo("UP");
        assertThat(response.version()).isEqualTo("1.0.0-SNAPSHOT");
        assertThat(response.timestamp()).isNotNull();
        assertThat(response.checks()).hasSize(2);
        
        HealthStatus appStatus = response.checks().get("application");
        assertThat(appStatus.status()).isEqualTo("UP");
        assertThat(appStatus.message()).isEqualTo("Application is running");
        
        HealthStatus dbStatus = response.checks().get("database");
        assertThat(dbStatus.status()).isEqualTo("UP");
        assertThat(dbStatus.message()).isEqualTo("Database connection is healthy");

        verify(connection).close();
        verify(statement).close();
    }

    @Test
    void getApplicationHealth_WhenDatabaseConnectionFails_ShouldReturnDownStatus() throws SQLException {
        // Given
        when(dataSource.getConnection()).thenThrow(new SQLException("Connection failed"));

        // When
        HealthResponse response = healthCheckService.getApplicationHealth();

        // Then
        assertThat(response.status()).isEqualTo("DOWN");
        assertThat(response.checks()).hasSize(2);
        
        HealthStatus appStatus = response.checks().get("application");
        assertThat(appStatus.status()).isEqualTo("UP");
        
        HealthStatus dbStatus = response.checks().get("database");
        assertThat(dbStatus.status()).isEqualTo("DOWN");
        assertThat(dbStatus.message()).contains("Database connection failed: Connection failed");
    }

    @Test
    void getApplicationHealth_WhenDatabaseConnectionIsClosed_ShouldReturnDownStatus() throws SQLException {
        // Given
        when(dataSource.getConnection()).thenReturn(connection);
        when(connection.isClosed()).thenReturn(true);

        // When
        HealthResponse response = healthCheckService.getApplicationHealth();

        // Then
        assertThat(response.status()).isEqualTo("DOWN");
        
        HealthStatus dbStatus = response.checks().get("database");
        assertThat(dbStatus.status()).isEqualTo("DOWN");
        assertThat(dbStatus.message()).isEqualTo("Database connection is closed");

        verify(connection).close();
    }

    @Test
    void getApplicationHealth_WhenDatabaseQueryFails_ShouldReturnDownStatus() throws SQLException {
        // Given
        when(dataSource.getConnection()).thenReturn(connection);
        when(connection.isClosed()).thenReturn(false);
        when(connection.createStatement()).thenReturn(statement);
        when(statement.execute("SELECT 1")).thenThrow(new SQLException("Query failed"));

        // When
        HealthResponse response = healthCheckService.getApplicationHealth();

        // Then
        assertThat(response.status()).isEqualTo("DOWN");
        
        HealthStatus dbStatus = response.checks().get("database");
        assertThat(dbStatus.status()).isEqualTo("DOWN");
        assertThat(dbStatus.message()).contains("Database connection failed: Query failed");

        verify(connection).close();
        verify(statement).close();
    }

    @Test
    void getApplicationHealth_WhenConnectionIsNull_ShouldReturnDownStatus() throws SQLException {
        // Given
        when(dataSource.getConnection()).thenReturn(null);

        // When
        HealthResponse response = healthCheckService.getApplicationHealth();

        // Then
        assertThat(response.status()).isEqualTo("DOWN");
        
        HealthStatus dbStatus = response.checks().get("database");
        assertThat(dbStatus.status()).isEqualTo("DOWN");
        assertThat(dbStatus.message()).isEqualTo("Database connection is closed");
    }
}