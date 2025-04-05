package com.ideaux.kdesk.user_service.client;

import com.ideaux.kdesk.user_service.model.UserCredentialDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.UUID;

@FeignClient(name = "LOGIN-SERVICE", path="/auth")
public interface LoginServiceClient {
    @PostMapping("/create")
    UserCredentialDto createUsers( UserCredentialDto userCredentials);

    @DeleteMapping("/remove/{userId}")
    String removeUser(@PathVariable UUID userId);
}