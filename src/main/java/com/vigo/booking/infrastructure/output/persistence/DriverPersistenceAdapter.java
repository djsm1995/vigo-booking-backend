package com.vigo.booking.infrastructure.output.persistence;

import com.vigo.booking.domain.repository.DriverRepository;
import com.vigo.booking.domain.repository.LocationJpaRepository;
import com.vigo.booking.infrastructure.output.LocationEntity;
import com.vigo.booking.infrastructure.output.UserEntity;
import com.vigo.booking.infrastructure.output.persistence.repository.JpaUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;


@Component
@RequiredArgsConstructor
public class DriverPersistenceAdapter implements DriverRepository {

    private final LocationJpaRepository locationRepository;
    private final JpaUserRepository userJpaRepository;

    @Override
    @Transactional
    public void updateLocation(Long driverId, Double latitude, Double longitude) {
        // 1. Buscamos si ya existe una ubicación para este conductor
        LocationEntity location = locationRepository.findById(driverId)
                .orElseGet(() -> {
                    // Si no existe, buscamos al usuario y creamos el registro de ubicación
                    UserEntity driver = userJpaRepository.findById(driverId)
                            .orElseThrow(() -> new RuntimeException("Conductor no existe"));
                    LocationEntity newLocation = new LocationEntity();
                    newLocation.setDriver(driver); // @MapsId tomará el ID de aquí automáticamente
                    return newLocation;
                    //return new LocationEntity(driverId, latitude, longitude, driver, LocalDateTime.now());
                });

        // 2. Actualizamos solo los datos de GPS
        location.setLatitude(latitude);
        location.setLongitude(longitude);
        location.setUpdatedAt(LocalDateTime.now());

        // 3. Guardamos en driver_locations
        locationRepository.save(location);
    }
}
