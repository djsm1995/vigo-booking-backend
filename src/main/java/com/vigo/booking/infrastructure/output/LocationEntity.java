package com.vigo.booking.infrastructure.output;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "driver_locations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LocationEntity {

    @Id
    private Long driverId; // Usamos el ID del usuario como Primary Key aquí

    private Double latitude;
    private Double longitude;

    @OneToOne
    @MapsId // Esto vincula el ID de esta tabla con el ID de UserEntity
    @JoinColumn(name = "driver_id")
    private UserEntity driver;

    private LocalDateTime updatedAt;
}
