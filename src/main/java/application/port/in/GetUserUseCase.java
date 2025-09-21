package application.port.in;

import java.util.Optional;

import domain.model.User;

public interface GetUserUseCase {
    Optional<User> getUserById(Long id);
    Optional<User> getUserByEmail(String email);
}
