package infrastructure.mapper;

import org.mapstruct.Mapper;

import domain.model.User;
import infrastructure.persistence.UserEntity;

@Mapper(componentModel = "cdi")
public interface UserPersistenceMapper {

    UserEntity toEntity(User user);

    User toDomain(UserEntity userEntity);   
}
