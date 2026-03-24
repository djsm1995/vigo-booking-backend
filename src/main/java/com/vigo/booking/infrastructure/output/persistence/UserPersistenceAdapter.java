package com.vigo.booking.infrastructure.output.persistence;

import com.vigo.booking.domain.model.User;
import com.vigo.booking.domain.repository.UserRepository;
import com.vigo.booking.infrastructure.output.UserEntity;
import com.vigo.booking.infrastructure.output.persistence.mapper.UserPersistenceMapper;
import com.vigo.booking.infrastructure.output.persistence.repository.JpaUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserPersistenceAdapter implements UserRepository {

    private final JpaUserRepository jpaRepository;
    private final UserPersistenceMapper mapper;

    @Override
    public Optional<User> findByDni(String dni) {
        return jpaRepository.findByDni(dni)
                .map(mapper::toDomain);
    }

    @Override
    public User save(User user) {
        UserEntity entity = mapper.toEntity(user);
        return mapper.toDomain(jpaRepository.save(entity));
    }
}
