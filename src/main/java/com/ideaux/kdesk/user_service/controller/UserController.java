package com.ideaux.kdesk.user_service.controller;

import com.ideaux.kdesk.user_service.customData.UserRole;
import com.ideaux.kdesk.user_service.entity.ProfileImageEntity;
import com.ideaux.kdesk.user_service.model.UserDto;
import com.ideaux.kdesk.user_service.model.UserStatisticsDTO;
import com.ideaux.kdesk.user_service.repository.ProfileImageRepository;
import com.ideaux.kdesk.user_service.service.UserService;
import com.ideaux.kdesk.user_service.service.UserStatisticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserStatisticsService userStatisticsService;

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
            @PathVariable(required = false) UUID userId
    ){

        return userService.blockAUser(userId);
    }
    @Operation(summary = "upload a profile Image",description = "upload a profile Image")
    @ApiResponses(value =
            {
                    @ApiResponse(responseCode = "200",description = "Success",useReturnTypeSchema = true),
                    @ApiResponse(responseCode = "400", description = "Invalid input"),

            }
    )
    @PutMapping("/unblock/{userId}")
    @ResponseStatus(HttpStatus.OK)
    public UserDto unblockUser(
            @PathVariable(required = false) UUID userId
    ){

        return userService.unblockAUser(userId);
    }

    @Operation(summary = "upload a profile Image",description = "upload a profile Image")
    @ApiResponses(value =
            {
                    @ApiResponse(responseCode = "200",description = "Success",useReturnTypeSchema = true),
                    @ApiResponse(responseCode = "400", description = "Invalid input"),

            }
    )
    @PutMapping(path = "/profileImage/{userId}",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.OK)
    public UserDto uploadProfileImage(
            @PathVariable(required = false) UUID userId,
            @Parameter(
                    description = "Image file to be uploaded (JPG, PNG, etc.)",
                    required = true,
                    content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE)
            )
            @RequestPart("image") MultipartFile image
    ) throws IOException {

        return userService.updateProfileImage(userId,image);
    }

    @Operation(summary = "get a profile Image",description = "get a profile Image")
    @ApiResponses(value =
            {
                    @ApiResponse(responseCode = "200",description = "Success",useReturnTypeSchema = true),
                    @ApiResponse(responseCode = "400", description = "Invalid input"),

            }
    )
    @GetMapping(path = "/profileImage/{imageId}",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<byte[]> getProfileImage(
            @PathVariable(required = false) UUID imageId
    ) throws IOException {

            ProfileImageEntity image=userService.getProfileImage(imageId);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.parseMediaType(image.getImageType()));
            return new ResponseEntity<>(image.getImageData(), headers, HttpStatus.OK);

    }

    @Operation(summary = "get role wise count for Dashboard",description = "get role wise count for Dashboard")
    @ApiResponses(value =
            {
                    @ApiResponse(responseCode = "200",description = "Success",useReturnTypeSchema = true),
                    @ApiResponse(responseCode = "400", description = "Invalid input"),

            }
    )
    @GetMapping("/statistics")
    public ResponseEntity<UserStatisticsDTO> getUserStatistics() {
        return ResponseEntity.ok(userStatisticsService.getUserStatistics());
    }
}
