package com.vigo.booking.application.ports.in;

import com.vigo.booking.domain.model.Location;

public interface UpdateLocationUseCase {
    void execute(Long driverId, Location location);
}
