package com.vigo.booking.infrastructure.output.persistence.repository;

import com.vigo.booking.infrastructure.output.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaUserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByDni(String dni);
}
