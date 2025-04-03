package com.ideaux.kdesk.user_service.controller;

import com.ideaux.kdesk.user_service.customData.UserRole;
import com.ideaux.kdesk.user_service.model.UserDto;
import com.ideaux.kdesk.user_service.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @Operation(summary = "Register User",description = "Register a new User")
    @ApiResponses(value =
            {
                    @ApiResponse(responseCode = "201",description = "Registered Successfully",useReturnTypeSchema = true),
                    @ApiResponse(responseCode = "400", description = "Invalid input"),
                    @ApiResponse(responseCode = "409",description = "User Already Exist with Same PhoneNUmber")
            }
    )
    @PostMapping("/Register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserDto registerUser(
            @RequestBody(required = true) @Valid UserDto userDto
    ){
        return userService.registerUser(userDto);
    }

    @Operation(summary = "Get All Users",description = "Get AllUsers and filter them based on Role")
    @ApiResponses(value =
            {
                    @ApiResponse(responseCode = "200",description = "Success",useReturnTypeSchema = true),
                    @ApiResponse(responseCode = "400", description = "Invalid input"),

            }
    )
    @GetMapping("/getAll")
    @ResponseStatus(HttpStatus.OK)
    public List<UserDto> getAllUser(
            @RequestParam(required = false) UserRole role
    ){
        return userService.getAllUser(role);
    }
}
