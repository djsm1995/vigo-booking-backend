package com.vigo.booking.infrastructure.output;

import com.vigo.booking.domain.model.UserType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 8)
    private String dni;

    private String password;

    @Enumerated(EnumType.STRING)
    private UserType type;
}
