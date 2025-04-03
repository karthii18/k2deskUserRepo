package com.ideaux.kdesk.user_service.constants;

import org.springframework.stereotype.Component;

@Component
public class ErrorMessages {

    public static final String USER_ALREADY_EXISTS ="User with same phoneNumber already exists";
    public static final String USER_NOT_EXISTS ="User with id %s not exists";

}
