package infrastructure.persistence;

import application.port.out.UserRepositoryPort;
import domain.model.User;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JpaUserRepositoryAdapterTest {

    @Mock
    private UserJpaRepository userJpaRepository;

    @Mock
    private UserMapper userMapper;

    @Mock
    private EntityManager entityManager;

    private JpaUserRepositoryAdapter adapter;

    @BeforeEach
    void setUp() {
        adapter = new JpaUserRepositoryAdapter(userJpaRepository, userMapper);
    }

    @Test
    void should_implement_user_repository_port() {
        // Then
        assertThat(adapter).isInstanceOf(UserRepositoryPort.class);
    }

    @Test
    void should_save_new_user_successfully() {
        // Given
        User inputUser = new User(null, "John Doe", "john.doe@example.com");
        UserEntity inputEntity = new UserEntity(null, "John Doe", "john.doe@example.com");
        UserEntity savedEntity = new UserEntity(1L, "John Doe", "john.doe@example.com");
        User expectedUser = new User(1L, "John Doe", "john.doe@example.com");

        when(userMapper.toEntity(inputUser)).thenReturn(inputEntity);
        when(userMapper.toDomain(inputEntity)).thenReturn(expectedUser);

        // When
        User result = adapter.save(inputUser);

        // Then
        assertThat(result).isEqualTo(expectedUser);
        verify(userJpaRepository).persist((UserEntity) any());
        verify(userMapper).toEntity(inputUser);
        verify(userMapper).toDomain(inputEntity);
        verifyNoMoreInteractions(userJpaRepository);
    }

    @Test
    void should_update_existing_user_successfully() {
        // Given
        User inputUser = new User(1L, "John Doe Updated", "john.updated@example.com");
        UserEntity inputEntity = new UserEntity(1L, "John Doe Updated", "john.updated@example.com");
        UserEntity mergedEntity = new UserEntity(1L, "John Doe Updated", "john.updated@example.com");
        User expectedUser = new User(1L, "John Doe Updated", "john.updated@example.com");

        when(userMapper.toEntity(inputUser)).thenReturn(inputEntity);
        when(userJpaRepository.getEntityManager()).thenReturn(entityManager);
        when(entityManager.merge(inputEntity)).thenReturn(mergedEntity);
        when(userMapper.toDomain(mergedEntity)).thenReturn(expectedUser);

        // When
        User result = adapter.save(inputUser);

        // Then
        assertThat(result).isEqualTo(expectedUser);
        verify(userJpaRepository).getEntityManager();
        verify(entityManager).merge(inputEntity);
        verify(userMapper).toEntity(inputUser);
        verify(userMapper).toDomain(mergedEntity);
        verify(userJpaRepository, never()).persist((UserEntity) any());
    }

    @Test
    void should_handle_null_id_as_new_user() {
        // Given
        User inputUser = new User(null, "New User", "new@example.com");
        UserEntity inputEntity = new UserEntity(null, "New User", "new@example.com");
        User expectedUser = new User(1L, "New User", "new@example.com");

        when(userMapper.toEntity(inputUser)).thenReturn(inputEntity);
        when(userMapper.toDomain(inputEntity)).thenReturn(expectedUser);

        // When
        adapter.save(inputUser);

        // Then
        verify(userJpaRepository).persist((UserEntity) any());
        verify(userJpaRepository, never()).getEntityManager();
    }

    @Test
    void should_find_user_by_id_successfully() {
        // Given
        Long userId = 1L;
        UserEntity entity = new UserEntity(1L, "John Doe", "john.doe@example.com");
        User expectedUser = new User(1L, "John Doe", "john.doe@example.com");

        when(userJpaRepository.findById(userId)).thenReturn(entity);
        when(userMapper.toDomain(entity)).thenReturn(expectedUser);

        // When
        Optional<User> result = adapter.findById(userId);

        // Then
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(expectedUser);
        verify(userJpaRepository).findById(userId);
        verify(userMapper).toDomain(entity);
    }

    @Test
    void should_return_empty_when_user_not_found_by_id() {
        // Given
        Long userId = 999L;
        when(userJpaRepository.findById(userId)).thenReturn(null);
        when(userMapper.toDomain(null)).thenReturn(null);

        // When
        Optional<User> result = adapter.findById(userId);

        // Then
        assertThat(result).isEmpty();
        verify(userJpaRepository).findById(userId);
        verify(userMapper).toDomain(null);
    }

    @Test
    void should_find_user_by_email_successfully() {
        // Given
        String email = "john.doe@example.com";
        UserEntity entity = new UserEntity(1L, "John Doe", email);
        User expectedUser = new User(1L, "John Doe", email);

        when(userJpaRepository.findByEmail(email)).thenReturn(entity);
        when(userMapper.toDomain(entity)).thenReturn(expectedUser);

        // When
        Optional<User> result = adapter.findByEmail(email);

        // Then
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(expectedUser);
        verify(userJpaRepository).findByEmail(email);
        verify(userMapper).toDomain(entity);
    }

    @Test
    void should_return_empty_when_user_not_found_by_email() {
        // Given
        String email = "nonexistent@example.com";
        when(userJpaRepository.findByEmail(email)).thenReturn(null);
        when(userMapper.toDomain(null)).thenReturn(null);

        // When
        Optional<User> result = adapter.findByEmail(email);

        // Then
        assertThat(result).isEmpty();
        verify(userJpaRepository).findByEmail(email);
        verify(userMapper).toDomain(null);
    }

    @Test
    void should_check_if_user_exists_by_email() {
        // Given
        String email = "john.doe@example.com";
        when(userJpaRepository.existsByEmail(email)).thenReturn(true);

        // When
        boolean result = adapter.existsByEmail(email);

        // Then
        assertThat(result).isTrue();
        verify(userJpaRepository).existsByEmail(email);
    }

    @Test
    void should_return_false_when_user_does_not_exist_by_email() {
        // Given
        String email = "nonexistent@example.com";
        when(userJpaRepository.existsByEmail(email)).thenReturn(false);

        // When
        boolean result = adapter.existsByEmail(email);

        // Then
        assertThat(result).isFalse();
        verify(userJpaRepository).existsByEmail(email);
    }

    @Test
    void should_delete_user_by_id() {
        // Given
        Long userId = 1L;

        // When
        adapter.deleteById(userId);

        // Then
        verify(userJpaRepository).deleteById(userId);
    }
}