package infrastructure.web;

import application.dto.UserRequest;
import application.dto.UserResponse;
import application.port.in.CreateUserUseCase;
import application.port.in.GetUserUseCase;
import domain.model.User;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.Optional;

@Path("/api/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Users", description = "User management operations")
public class UserResource {

    @Inject
    CreateUserUseCase createUserUseCase;

    @Inject
    GetUserUseCase getUserUseCase;

    @POST
    @Operation(
        summary = "Create a new user",
        description = "Creates a new user with the provided information"
    )
    public Response createUser(@Valid UserRequest request) {
        // Convert DTO to domain model
        User user = new User(null, request.name(), request.email());
        
        // Execute use case
        User createdUser = createUserUseCase.createUser(user);
        
        // Convert domain model to response DTO
        UserResponse response = new UserResponse(
            createdUser.id(),
            createdUser.name(),
            createdUser.email()
        );
        
        return Response.status(Response.Status.CREATED).entity(response).build();
    }

    @GET
    @Path("/{id}")
    @Operation(
        summary = "Get user by ID",
        description = "Retrieves a user by their unique identifier"
    )
    public Response getUserById(@PathParam("id") Long id) {
        Optional<User> user = getUserUseCase.getUserById(id);
        
        if (user.isPresent()) {
            UserResponse response = new UserResponse(
                user.get().id(),
                user.get().name(),
                user.get().email()
            );
            return Response.ok(response).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"User not found\"}")
                    .build();
        }
    }

    @GET
    @Path("/email/{email}")
    @Operation(
        summary = "Get user by email",
        description = "Retrieves a user by their email address"
    )
    public Response getUserByEmail(@PathParam("email") String email) {
        Optional<User> user = getUserUseCase.getUserByEmail(email);
        
        if (user.isPresent()) {
            UserResponse response = new UserResponse(
                user.get().id(),
                user.get().name(),
                user.get().email()
            );
            return Response.ok(response).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"User not found\"}")
                    .build();
        }
    }
}