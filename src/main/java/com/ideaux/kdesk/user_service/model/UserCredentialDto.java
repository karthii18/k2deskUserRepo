package com.ideaux.kdesk.user_service.model;


import com.ideaux.kdesk.user_service.customData.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserCredentialDto {
    private UUID credentialId;
    private UUID userId;
    private String username;
    private String password;
    private String email;
    private String phoneNumber;
    private UserRole role;
}