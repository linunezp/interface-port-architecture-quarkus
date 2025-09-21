package domain.model;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class UserTest {

    @Test
    void should_create_user_with_all_fields() {
        // Given
        Long id = 1L;
        String name = "John Doe";
        String email = "john.doe@example.com";

        // When
        User user = new User(id, name, email);

        // Then
        assertThat(user.id()).isEqualTo(id);
        assertThat(user.name()).isEqualTo(name);
        assertThat(user.email()).isEqualTo(email);
    }

    @Test
    void should_create_user_without_id() {
        // Given
        String name = "Jane Doe";
        String email = "jane.doe@example.com";

        // When
        User user = new User(null, name, email);

        // Then
        assertThat(user.id()).isNull();
        assertThat(user.name()).isEqualTo(name);
        assertThat(user.email()).isEqualTo(email);
    }

    @Test
    void should_be_equal_when_same_fields() {
        // Given
        User user1 = new User(1L, "John Doe", "john.doe@example.com");
        User user2 = new User(1L, "John Doe", "john.doe@example.com");

        // When & Then
        assertThat(user1).isEqualTo(user2);
        assertThat(user1.hashCode()).isEqualTo(user2.hashCode());
    }

    @Test
    void should_not_be_equal_when_different_fields() {
        // Given
        User user1 = new User(1L, "John Doe", "john.doe@example.com");
        User user2 = new User(2L, "Jane Doe", "jane.doe@example.com");

        // When & Then
        assertThat(user1).isNotEqualTo(user2);
    }

    @Test
    void should_have_string_representation() {
        // Given
        User user = new User(1L, "John Doe", "john.doe@example.com");

        // When
        String stringRepresentation = user.toString();

        // Then
        assertThat(stringRepresentation).contains("1", "John Doe", "john.doe@example.com");
    }
}