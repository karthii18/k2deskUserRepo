package com.ideaux.kdesk.user_service.constants;

import org.springframework.stereotype.Component;

@Component
public class ErrorMessages {

    public static final String USER_ALREADY_EXISTS ="User with same phoneNumber already exists";
    public static final String USER_NOT_EXISTS ="User with id %s not exists";


    public static final String REVIEW_EXIST ="User already provide review for the provider";
    public static final String REVIEW_NOT_FOUND ="Review with id  not found";

    public static final String PROFILE_IMAGE_NOT_FOUND ="ProfileImage with id  not found";

}
