package com.vigo.booking.domain.service;

import com.vigo.booking.application.ports.in.LoginUseCase;
import com.vigo.booking.domain.model.User;
import com.vigo.booking.domain.model.UserType;
import com.vigo.booking.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginService implements LoginUseCase {

    private final UserRepository userRepository; // Puerto de salida

    @Override
    public User execute(String dni, String password, UserType type) {
        // Validación Atómica del DNI
        if (dni == null || dni.length() != 8 || !dni.matches("\\d+")) {
            throw new IllegalArgumentException("El DNI debe tener exactamente 8 dígitos numéricos.");
        }

        return userRepository.findByDni(dni)
                .filter(user -> user.password().equals(password)) // En prod usaríamos BCrypt
                .filter(user -> user.type() == type)
                .orElseThrow(() -> new RuntimeException("Credenciales inválidas para el tipo de usuario: " + type));
    }
}