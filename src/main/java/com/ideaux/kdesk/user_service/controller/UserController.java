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
import java.util.UUID;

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

    @Operation(summary = "Get A User By Id",description = "Get a user Details by The Id Of the User")
    @ApiResponses(value =
            {
                    @ApiResponse(responseCode = "200",description = "Success",useReturnTypeSchema = true),
                    @ApiResponse(responseCode = "400", description = "Invalid input"),

            }
    )
    @GetMapping("/{userId}")
    @ResponseStatus(HttpStatus.OK)
    public UserDto getUserById(
            @PathVariable(required = false) UUID userId
    ){
        return userService.getUserById(userId);
    }


    @Operation(summary = "Delete A User By Id",description = "Delete a user Details by The Id Of the User")
    @ApiResponses(value =
            {
                    @ApiResponse(responseCode = "200",description = "Success",useReturnTypeSchema = true),
                    @ApiResponse(responseCode = "400", description = "Invalid input"),

            }
    )
    @DeleteMapping("/{userId}")
    @ResponseStatus(HttpStatus.OK)
    public String deleteUser(
            @PathVariable(required = false) UUID userId
    ){
         userService.deleteById(userId);
         return "Deleted Successfully";
    }

    @Operation(summary = "Update User",description = "Update a user Details")
    @ApiResponses(value =
            {
                    @ApiResponse(responseCode = "200",description = "Success",useReturnTypeSchema = true),
                    @ApiResponse(responseCode = "400", description = "Invalid input"),

            }
    )
    @PutMapping("/update")
    @ResponseStatus(HttpStatus.OK)
    public UserDto update(
            @RequestBody(required = false) UserDto requestBody
    ){

        return userService.updateUser(requestBody);
    }
    @Operation(summary = "block a  User",description = "block a  User")
    @ApiResponses(value =
            {
                    @ApiResponse(responseCode = "200",description = "Success",useReturnTypeSchema = true),
                    @ApiResponse(responseCode = "400", description = "Invalid input"),

            }
    )
    @PutMapping("/block/{userId}")
    @ResponseStatus(HttpStatus.OK)
    public UserDto blockUser(
            @RequestBody(required = false) UserDto requestBody
    ){

        return userService.updateUser(requestBody);
    }
}
