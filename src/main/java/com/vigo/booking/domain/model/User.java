package com.vigo.booking.domain.model;

public record User(
        Long id,
        String dni,
        String password,
        UserType type // Enum: CUSTOMER, DRIVER
) {}