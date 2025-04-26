package com.ideaux.kdesk.user_service.model;

import com.ideaux.kdesk.user_service.customData.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Value;

import java.io.Serializable;
import java.util.UUID;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto{
    UUID userId;
    @NotBlank(message = "Name is required")
    String firstName;
    String lastName;
    @Email(message = "Email should be valid")
    String email;
    @Pattern(regexp = "^(\\+91[\\-\\s]?)?[6789]\\d{9}$", message = "Please enter a valid Indian phone number")
    String phoneNumber;
    @NotBlank(message = "Address cannot be Empty")
    String address;
    String state;
    @Pattern(regexp = "^[1-9][0-9]{5}$", message = "PIN code must be a valid 6-digit Indian postal code")
    String pinCode;
    @NotNull(message = "User role cannot be null")
    UserRole role;
    private UUID profileImage;
    private boolean isActive=true;
}