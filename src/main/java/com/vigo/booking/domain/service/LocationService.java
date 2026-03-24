package com.vigo.booking.domain.service;

import com.vigo.booking.application.ports.in.UpdateLocationUseCase;
import com.vigo.booking.domain.model.Location;
import com.vigo.booking.domain.repository.DriverRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class LocationService implements UpdateLocationUseCase {

    private final DriverRepository driverRepository; // Necesitarás crear este puerto de salida

    @Override
    @Transactional
    public void execute(Long driverId, Location location) {
        // Buscamos al conductor y actualizamos su última ubicación conocida
        driverRepository.updateLocation(driverId, location.latitude(), location.longitude());
    }
}
