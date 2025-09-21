package integration;

import application.service.UserService;
import domain.model.User;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@QuarkusTest
class UserIntegrationTest {

    @Inject
    UserService userService;

    @Test
    @Transactional
    void should_create_and_save_user_successfully() {
        // Given
        User newUser = new User(null, "Integration Test User", "integration@test.com");

        // When
        User savedUser = userService.createUser(newUser);

        // Then
        assertThat(savedUser).isNotNull();
        assertThat(savedUser.id()).isNotNull();
        assertThat(savedUser.name()).isEqualTo("Integration Test User");
        assertThat(savedUser.email()).isEqualTo("integration@test.com");
    }

    @Test
    @Transactional
    void should_create_user_with_null_id() {
        // Given
        User userWithNullId = new User(null, "User Without ID", "nullid@test.com");

        // When
        User savedUser = userService.createUser(userWithNullId);

        // Then
        assertThat(savedUser).isNotNull();
        assertThat(savedUser.id()).isNotNull(); // Should get an auto-generated ID
        assertThat(savedUser.name()).isEqualTo("User Without ID");
        assertThat(savedUser.email()).isEqualTo("nullid@test.com");
    }

    @Test
    @Transactional
    void should_create_and_then_find_user_by_id() {
        // Given
        User newUser = new User(null, "Find By ID User", "findbyid@test.com");

        // When
        User savedUser = userService.createUser(newUser);
        Optional<User> foundUser = userService.getUserById(savedUser.id());

        // Then
        assertThat(foundUser).isPresent();
        assertThat(foundUser.get().id()).isEqualTo(savedUser.id());
        assertThat(foundUser.get().name()).isEqualTo("Find By ID User");
        assertThat(foundUser.get().email()).isEqualTo("findbyid@test.com");
    }

    @Test
    @Transactional
    void should_create_and_then_find_user_by_email() {
        // Given
        User newUser = new User(null, "Find By Email User", "findbyemail@test.com");

        // When
        User savedUser = userService.createUser(newUser);
        Optional<User> foundUser = userService.getUserByEmail("findbyemail@test.com");

        // Then
        assertThat(foundUser).isPresent();
        assertThat(foundUser.get().id()).isEqualTo(savedUser.id());
        assertThat(foundUser.get().name()).isEqualTo("Find By Email User");
        assertThat(foundUser.get().email()).isEqualTo("findbyemail@test.com");
    }

    @Test
    @Transactional
    void should_return_empty_when_user_not_found_by_id() {
        // Given
        Long nonExistentId = 999999L;

        // When
        Optional<User> foundUser = userService.getUserById(nonExistentId);

        // Then
        assertThat(foundUser).isEmpty();
    }

    @Test
    @Transactional
    void should_return_empty_when_user_not_found_by_email() {
        // Given
        String nonExistentEmail = "nonexistent@test.com";

        // When
        Optional<User> foundUser = userService.getUserByEmail(nonExistentEmail);

        // Then
        assertThat(foundUser).isEmpty();
    }
}