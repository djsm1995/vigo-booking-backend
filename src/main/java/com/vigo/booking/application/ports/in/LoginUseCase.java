package com.vigo.booking.application.ports.in;

import com.vigo.booking.domain.model.User;
import com.vigo.booking.domain.model.UserType;

public interface LoginUseCase {
    User execute(String dni, String password, UserType type);
}
