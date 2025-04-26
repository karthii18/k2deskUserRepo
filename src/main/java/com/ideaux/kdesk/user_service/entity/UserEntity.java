package com.ideaux.kdesk.user_service.entity;

import com.ideaux.kdesk.user_service.customData.UserRole;
import com.netflix.discovery.converters.Auto;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.UUID;

@Entity
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserEntity extends AuditEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(unique = true, nullable = false)
    private UUID userId;

    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String address;
    private String state;
    private String pinCode;
    private UUID profileImage;
    @Enumerated(EnumType.STRING)
    @Column( name="role" ,nullable = false)
    private UserRole role;
    @Column()
    private boolean isActive=true;
}
