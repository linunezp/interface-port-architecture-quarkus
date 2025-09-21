package application.service;

import application.port.out.UserRepositoryPort;
import domain.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepositoryPort userRepositoryPort;

    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService(userRepositoryPort);
    }

    @Test
    void should_create_user_successfully() {
        // Given
        User inputUser = new User(null, "John Doe", "john.doe@example.com");
        User savedUser = new User(1L, "John Doe", "john.doe@example.com");
        when(userRepositoryPort.save(any(User.class))).thenReturn(savedUser);

        // When
        User result = userService.createUser(inputUser);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.id()).isEqualTo(1L);
        assertThat(result.name()).isEqualTo("John Doe");
        assertThat(result.email()).isEqualTo("john.doe@example.com");
        verify(userRepositoryPort).save(inputUser);
    }

    @Test
    void should_create_user_with_existing_id() {
        // Given
        User inputUser = new User(2L, "Jane Doe", "jane.doe@example.com");
        User savedUser = new User(2L, "Jane Doe", "jane.doe@example.com");
        when(userRepositoryPort.save(any(User.class))).thenReturn(savedUser);

        // When
        User result = userService.createUser(inputUser);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.id()).isEqualTo(2L);
        assertThat(result.name()).isEqualTo("Jane Doe");
        assertThat(result.email()).isEqualTo("jane.doe@example.com");
        verify(userRepositoryPort).save(inputUser);
    }

    @Test
    void should_delegate_to_repository() {
        // Given
        User user = new User(1L, "Test User", "test@example.com");
        when(userRepositoryPort.save(user)).thenReturn(user);

        // When
        userService.createUser(user);

        // Then
        verify(userRepositoryPort).save(user);
    }

    // GetUserUseCase Tests

    @Test
    void should_get_user_by_id_successfully() {
        // Given
        Long userId = 1L;
        User expectedUser = new User(1L, "John Doe", "john.doe@example.com");
        when(userRepositoryPort.findById(userId)).thenReturn(Optional.of(expectedUser));

        // When
        Optional<User> result = userService.getUserById(userId);

        // Then
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(expectedUser);
        verify(userRepositoryPort).findById(userId);
    }

    @Test
    void should_return_empty_when_user_not_found_by_id() {
        // Given
        Long userId = 999L;
        when(userRepositoryPort.findById(userId)).thenReturn(Optional.empty());

        // When
        Optional<User> result = userService.getUserById(userId);

        // Then
        assertThat(result).isEmpty();
        verify(userRepositoryPort).findById(userId);
    }

    @Test
    void should_get_user_by_email_successfully() {
        // Given
        String email = "john.doe@example.com";
        User expectedUser = new User(1L, "John Doe", email);
        when(userRepositoryPort.findByEmail(email)).thenReturn(Optional.of(expectedUser));

        // When
        Optional<User> result = userService.getUserByEmail(email);

        // Then
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(expectedUser);
        verify(userRepositoryPort).findByEmail(email);
    }

    @Test
    void should_return_empty_when_user_not_found_by_email() {
        // Given
        String email = "nonexistent@example.com";
        when(userRepositoryPort.findByEmail(email)).thenReturn(Optional.empty());

        // When
        Optional<User> result = userService.getUserByEmail(email);

        // Then
        assertThat(result).isEmpty();
        verify(userRepositoryPort).findByEmail(email);
    }
}