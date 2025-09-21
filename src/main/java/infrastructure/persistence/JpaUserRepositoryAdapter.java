package infrastructure.persistence;

import application.port.out.UserRepositoryPort;
import domain.model.User;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import java.util.Optional;

@ApplicationScoped
public class JpaUserRepositoryAdapter implements UserRepositoryPort {

    private final UserJpaRepository userJpaRepository;
    private final UserMapper userMapper;

    public JpaUserRepositoryAdapter(UserJpaRepository userJpaRepository, UserMapper userMapper) {
        this.userJpaRepository = userJpaRepository;
        this.userMapper = userMapper;
    }

    @Override
    @Transactional
    public User save(User user) {
        UserEntity entity = userMapper.toEntity(user);
        
        // If it's a new user (id is null), persist it
        if (entity.getId() == null) {
            userJpaRepository.persist(entity);
        } else {
            // If it's an existing user, merge the changes
            entity = userJpaRepository.getEntityManager().merge(entity);
        }
        
        return userMapper.toDomain(entity);
    }

    @Override
    public Optional<User> findById(Long id) {
        UserEntity entity = userJpaRepository.findById(id);
        return Optional.ofNullable(userMapper.toDomain(entity));
    }

    @Override
    public Optional<User> findByEmail(String email) {
        UserEntity entity = userJpaRepository.findByEmail(email);
        return Optional.ofNullable(userMapper.toDomain(entity));
    }

    @Override
    public boolean existsByEmail(String email) {
        return userJpaRepository.existsByEmail(email);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        userJpaRepository.deleteById(id);
    }
}