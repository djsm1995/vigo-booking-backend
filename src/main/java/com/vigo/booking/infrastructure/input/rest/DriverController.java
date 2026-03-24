package com.vigo.booking.infrastructure.input.rest;

import com.vigo.booking.application.ports.in.UpdateLocationUseCase;
import com.vigo.booking.domain.model.Location;
import com.vigo.booking.infrastructure.input.rest.api.DriversApi;
import com.vigo.booking.infrastructure.input.rest.model.LocationUpdate;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class DriverController implements DriversApi {

    // Inyectamos el caso de uso correcto para localización
    private final UpdateLocationUseCase updateLocationUseCase;

    @Override
    public ResponseEntity<Void> updateDriverLocation(
            Long driverId,
            @Valid LocationUpdate locationUpdate
    ) {
        updateLocationUseCase.execute(
                driverId,
                new Location(locationUpdate.getLatitude(), locationUpdate.getLongitude())
        );
        return ResponseEntity.noContent().build();
    }

}
