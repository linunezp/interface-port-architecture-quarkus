package infrastructure.persistence;

import domain.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UserMapperTest {

    private UserMapper userMapper;

    @BeforeEach
    void setUp() {
        userMapper = new UserMapper();
    }

    @Test
    void should_map_user_to_entity() {
        // Given
        User user = new User(1L, "John Doe", "john.doe@example.com");

        // When
        UserEntity entity = userMapper.toEntity(user);

        // Then
        assertThat(entity).isNotNull();
        assertThat(entity.getId()).isEqualTo(1L);
        assertThat(entity.getName()).isEqualTo("John Doe");
        assertThat(entity.getEmail()).isEqualTo("john.doe@example.com");
    }

    @Test
    void should_map_entity_to_user() {
        // Given
        UserEntity entity = new UserEntity(1L, "Jane Doe", "jane.doe@example.com");

        // When
        User user = userMapper.toDomain(entity);

        // Then
        assertThat(user).isNotNull();
        assertThat(user.id()).isEqualTo(1L);
        assertThat(user.name()).isEqualTo("Jane Doe");
        assertThat(user.email()).isEqualTo("jane.doe@example.com");
    }

    @Test
    void should_handle_null_user_when_mapping_to_entity() {
        // When
        UserEntity entity = userMapper.toEntity(null);

        // Then
        assertThat(entity).isNull();
    }

    @Test
    void should_handle_null_entity_when_mapping_to_domain() {
        // When
        User user = userMapper.toDomain(null);

        // Then
        assertThat(user).isNull();
    }

    @Test
    void should_map_user_with_null_id_to_entity() {
        // Given
        User user = new User(null, "New User", "new@example.com");

        // When
        UserEntity entity = userMapper.toEntity(user);

        // Then
        assertThat(entity).isNotNull();
        assertThat(entity.getId()).isNull();
        assertThat(entity.getName()).isEqualTo("New User");
        assertThat(entity.getEmail()).isEqualTo("new@example.com");
    }

    @Test
    void should_map_entity_with_null_id_to_user() {
        // Given
        UserEntity entity = new UserEntity(null, "New User", "new@example.com");

        // When
        User user = userMapper.toDomain(entity);

        // Then
        assertThat(user).isNotNull();
        assertThat(user.id()).isNull();
        assertThat(user.name()).isEqualTo("New User");
        assertThat(user.email()).isEqualTo("new@example.com");
    }

    @Test
    void should_preserve_all_fields_in_bidirectional_mapping() {
        // Given
        User originalUser = new User(42L, "Test User", "test@example.com");

        // When
        UserEntity entity = userMapper.toEntity(originalUser);
        User mappedBackUser = userMapper.toDomain(entity);

        // Then
        assertThat(mappedBackUser).isEqualTo(originalUser);
    }
}