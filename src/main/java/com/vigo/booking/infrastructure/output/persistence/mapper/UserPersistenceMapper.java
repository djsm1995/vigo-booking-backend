package com.vigo.booking.infrastructure.output.persistence.mapper;

import com.vigo.booking.domain.model.User;
import com.vigo.booking.infrastructure.output.UserEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserPersistenceMapper {
    // Transforma lo que viene de la DB a tu modelo de negocio
    User toDomain(UserEntity entity);

    // Transforma tu modelo de negocio a la entidad de la DB
    UserEntity toEntity(User domain);
}
