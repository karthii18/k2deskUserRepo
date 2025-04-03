package com.ideaux.kdesk.user_service.model;

import lombok.AllArgsConstructor;

import java.util.Map;

@AllArgsConstructor
public class ValidationError{
    private int status;
    private String message;
    private Map<String, String> errors;




}