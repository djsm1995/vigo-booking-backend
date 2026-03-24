package com.vigo.booking.domain.repository;

import com.vigo.booking.domain.model.User;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findByDni(String dni);
    User save(User user);
}
