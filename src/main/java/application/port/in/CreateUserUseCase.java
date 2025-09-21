package application.port.in;

import domain.model.User;

public interface CreateUserUseCase {
    User createUser(User user);

}
