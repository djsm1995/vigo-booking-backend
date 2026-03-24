package com.vigo.booking.domain.repository;

public interface DriverRepository {
    void updateLocation(Long driverId, Double latitude, Double longitude);
}
