package com.vigo.booking.domain.model;

public record Location(Double latitude, Double longitude) {
    public Location {
        if (latitude < -90 || latitude > 90) throw new IllegalArgumentException("Latitud inválida");
        if (longitude < -180 || longitude > 180) throw new IllegalArgumentException("Longitud inválida");
    }
}
