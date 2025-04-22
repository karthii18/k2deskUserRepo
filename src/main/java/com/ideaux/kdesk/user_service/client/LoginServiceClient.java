package com.ideaux.kdesk.user_service.client;

import com.ideaux.kdesk.user_service.model.UserCredentialDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@FeignClient(name = "LOGIN-SERVICE", path="/auth")
public interface LoginServiceClient {
    @PostMapping("/create")
    UserCredentialDto createUsers( UserCredentialDto userCredentials);

    @DeleteMapping("/remove/{userId}")
    String removeUser(@PathVariable UUID userId);

    @PutMapping("/activate/{userId}")
    UserCredentialDto activateUser(@PathVariable UUID userId);

    @PutMapping("/block/{userId}")
    UserCredentialDto blockUser(@PathVariable UUID userId);
}