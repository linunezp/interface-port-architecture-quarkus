package infrastructure.web;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.Matchers.emptyString;

@QuarkusTest
class HealthResourceTest {

    @Test
    void getHealth_ShouldReturnHealthStatus() {
        given()
                .when()
                .get("/health")
                .then()
                .statusCode(anyOf(equalTo(200), equalTo(503)))
                .contentType(ContentType.JSON)
                .body("status", anyOf(equalTo("UP"), equalTo("DOWN")))
                .body("version", equalTo("1.0.0-SNAPSHOT"))
                .body("timestamp", notNullValue())
                .body("checks", notNullValue())
                .body("checks.application", notNullValue())
                .body("checks.database", notNullValue());
    }

    @Test
    void getHealth_ShouldReturnApplicationCheck() {
        given()
                .when()
                .get("/health")
                .then()
                .statusCode(anyOf(equalTo(200), equalTo(503)))
                .body("checks.application.status", equalTo("UP"))
                .body("checks.application.message", equalTo("Application is running"));
    }

    @Test
    void getHealth_ShouldReturnDatabaseCheck() {
        given()
                .when()
                .get("/health")
                .then()
                .statusCode(anyOf(equalTo(200), equalTo(503)))
                .body("checks.database.status", anyOf(equalTo("UP"), equalTo("DOWN")))
                .body("checks.database.message", notNullValue());
    }

    @Test
    void getHealth_ShouldHaveCorrectContentType() {
        given()
                .when()
                .get("/health")
                .then()
                .statusCode(anyOf(equalTo(200), equalTo(503)))
                .contentType(ContentType.JSON)
                .header("Content-Type", containsString("application/json"));
    }

    @Test
    void getHealth_ShouldReturnTimestamp() {
        given()
                .when()
                .get("/health")
                .then()
                .statusCode(anyOf(equalTo(200), equalTo(503)))
                .body("timestamp", notNullValue())
                .body("timestamp", is(not(emptyString())));
    }

    @Test
    void getHealth_ShouldReturnVersion() {
        given()
                .when()
                .get("/health")
                .then()
                .statusCode(anyOf(equalTo(200), equalTo(503)))
                .body("version", notNullValue())
                .body("version", equalTo("1.0.0-SNAPSHOT"));
    }

    @Test
    void getHealth_ShouldReturnAllRequiredChecks() {
        given()
                .when()
                .get("/health")
                .then()
                .statusCode(anyOf(equalTo(200), equalTo(503)))
                .body("checks", notNullValue())
                .body("checks.size()", equalTo(2))
                .body("checks.containsKey('application')", equalTo(true))
                .body("checks.containsKey('database')", equalTo(true));
    }
}