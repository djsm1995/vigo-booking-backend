package com.vigo.booking.infrastructure.input.rest;

import com.vigo.booking.application.ports.in.LoginUseCase;
import com.vigo.booking.domain.model.UserType;
import com.vigo.booking.infrastructure.input.rest.api.AuthApi;
import com.vigo.booking.infrastructure.input.rest.model.LoginRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController implements AuthApi { // AuthApi es la interfaz generada por Maven

    private final LoginUseCase loginUseCase;

    @Override
    public ResponseEntity<Void> authLoginCustomerPost(LoginRequest loginRequest) {
        loginUseCase.execute(
                loginRequest.getDni(),
                loginRequest.getPassword(),
                UserType.CUSTOMER
        );
        return ResponseEntity.ok().build();
    }

    @Override
    public ResponseEntity<Void> authLoginDriverPost(LoginRequest loginRequest) {
        loginUseCase.execute(
                loginRequest.getDni(),
                loginRequest.getPassword(),
                UserType.DRIVER
        );
        return ResponseEntity.ok().build();
    }
}