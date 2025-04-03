package com.ideaux.kdesk.user_service.entity;

import com.ideaux.kdesk.user_service.customData.UserRole;
import com.netflix.discovery.converters.Auto;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(unique = true, nullable = false)
    private UUID userId;

    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String address;
    private String state;
    private String pinCode;
    @Enumerated(EnumType.STRING)
    @Column( name="role" ,nullable = false)
    private UserRole role;
}
