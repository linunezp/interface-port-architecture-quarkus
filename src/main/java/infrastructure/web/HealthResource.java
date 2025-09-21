package infrastructure.web;

import application.dto.HealthResponse;
import application.service.HealthCheckService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Path("/health")
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Health", description = "Application health check operations")
public class HealthResource {

    @Inject
    HealthCheckService healthCheckService;

    @GET
    @Operation(summary = "Get application health status", description = "Returns the health status of the application and its dependencies")
    public Response getHealth() {
        HealthResponse health = healthCheckService.getApplicationHealth();
        
        // Return 200 if UP, 503 if DOWN
        Response.Status status = "UP".equals(health.status()) ? 
                Response.Status.OK : Response.Status.SERVICE_UNAVAILABLE;
        
        return Response.status(status)
                .entity(health)
                .build();
    }
}