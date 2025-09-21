package infrastructure.web;

import application.dto.UserRequest;
import application.dto.UserResponse;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.*;

@QuarkusTest
class UserResourceTest {

    @Test
    @Transactional
    void should_create_user_successfully() {
        UserRequest request = new UserRequest("John Doe", "john.doe@example.com");

        given()
            .contentType(ContentType.JSON)
            .body(request)
            .when().post("/api/users")
            .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("name", equalTo("John Doe"))
                .body("email", equalTo("john.doe@example.com"));
    }

    @Test
    @Transactional
    void should_return_400_when_creating_user_with_invalid_data() {
        UserRequest request = new UserRequest("", "invalid-email");

        given()
            .contentType(ContentType.JSON)
            .body(request)
            .when().post("/api/users")
            .then()
                .statusCode(400);
    }

    @Test
    @Transactional
    void should_get_user_by_id_successfully() {
        // First create a user
        UserRequest request = new UserRequest("Jane Doe", "jane.doe@example.com");
        
        UserResponse createdUser = given()
            .contentType(ContentType.JSON)
            .body(request)
            .when().post("/api/users")
            .then()
                .statusCode(201)
                .extract().as(UserResponse.class);

        // Then get the user by ID
        given()
            .when().get("/api/users/{id}", createdUser.id())
            .then()
                .statusCode(200)
                .body("id", equalTo(createdUser.id().intValue()))
                .body("name", equalTo("Jane Doe"))
                .body("email", equalTo("jane.doe@example.com"));
    }

    @Test
    void should_return_404_when_user_not_found_by_id() {
        given()
            .when().get("/api/users/{id}", 999999L)
            .then()
                .statusCode(404)
                .body(containsString("User not found"));
    }

    @Test
    @Transactional
    void should_get_user_by_email_successfully() {
        // First create a user
        UserRequest request = new UserRequest("Bob Smith", "bob.smith@example.com");
        
        given()
            .contentType(ContentType.JSON)
            .body(request)
            .when().post("/api/users")
            .then()
                .statusCode(201);

        // Then get the user by email
        given()
            .when().get("/api/users/email/{email}", "bob.smith@example.com")
            .then()
                .statusCode(200)
                .body("name", equalTo("Bob Smith"))
                .body("email", equalTo("bob.smith@example.com"));
    }

    @Test
    void should_return_404_when_user_not_found_by_email() {
        given()
            .when().get("/api/users/email/{email}", "nonexistent@example.com")
            .then()
                .statusCode(404)
                .body(containsString("User not found"));
    }

    @Test
    @Transactional
    void should_return_400_when_creating_user_with_blank_name() {
        UserRequest request = new UserRequest("", "valid@example.com");

        given()
            .contentType(ContentType.JSON)
            .body(request)
            .when().post("/api/users")
            .then()
                .statusCode(400);
    }

    @Test
    @Transactional
    void should_return_400_when_creating_user_with_invalid_email() {
        UserRequest request = new UserRequest("Valid Name", "invalid-email");

        given()
            .contentType(ContentType.JSON)
            .body(request)
            .when().post("/api/users")
            .then()
                .statusCode(400);
    }
}