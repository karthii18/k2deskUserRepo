package com.ideaux.kdesk.user_service.service;

import com.ideaux.kdesk.user_service.client.LoginServiceClient;
import com.ideaux.kdesk.user_service.customData.UserRole;
import com.ideaux.kdesk.user_service.entity.ProfileImageEntity;
import com.ideaux.kdesk.user_service.entity.UserEntity;
import com.ideaux.kdesk.user_service.exception.BadRequestException;
import com.ideaux.kdesk.user_service.exception.RecordNotFoundException;
import com.ideaux.kdesk.user_service.model.UserCredentialDto;
import com.ideaux.kdesk.user_service.model.UserDto;
import com.ideaux.kdesk.user_service.repository.ProfileImageRepository;
import com.ideaux.kdesk.user_service.service.persistence.UserServicePersistence;
import com.ideaux.kdesk.user_service.specification.UserSpecification;
import jakarta.transaction.Transactional;
import jakarta.validation.constraints.Null;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.beans.Transient;
import java.io.IOException;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import static com.ideaux.kdesk.user_service.constants.ErrorMessages.PROFILE_IMAGE_NOT_FOUND;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserServicePersistence userPersistence;
    private final ModelMapper modelMapper;
    private final UserSpecification userSpecification;
    private final LoginServiceClient loginServiceClient;
    private final ProfileImageRepository profileImageRepository;

    @Transactional
    public UserDto registerUser(UserDto userDto) {
        // Save the user details
        UserDto savedUser = modelMapper.map(userPersistence.create(userDto), UserDto.class);

        UserCredentialDto credentials = UserCredentialDto.builder()
                .userId(savedUser.getUserId())
                .username(savedUser.getEmail())
                .phoneNumber(savedUser.getPhoneNumber())
                .email(savedUser.getEmail())
                .role(savedUser.getRole())
                .build();

        UserCredentialDto response = loginServiceClient.createUsers(credentials);


        if(response.getCredentialId() == null) {
            throw new BadRequestException("Failed to create user credentials");
        }

        return savedUser;
    }

    public List<UserDto> getAllUser(UserRole role) {
        Specification<UserEntity> userSpec=userSpecification.hasRole(role);
       return userPersistence.getAllUsers(userSpec)
               .stream()
               .map(userEntity->modelMapper.map(userEntity, UserDto.class))
               .collect(Collectors.toList());
    }

    public UserDto getUserById(UUID userId) {

        return modelMapper.map(userPersistence.getUserByUserId(userId),UserDto.class);

    }
    @Transactional
    public void deleteById(UUID userId) {
        loginServiceClient.removeUser(userId);
         userPersistence.deleteUser(userId);

    }

    public UserDto updateUser(UserDto requestBody) {
        UserEntity userEntity = userPersistence.getUserByUserId(requestBody.getUserId());

        requestBody.setPhoneNumber(userEntity.getPhoneNumber());
        requestBody.setRole(userEntity.getRole());
        userEntity=modelMapper.map(requestBody, UserEntity.class);

      return  modelMapper.map(userPersistence.update(userEntity), UserDto.class);
    }
    @Transactional
    public UserDto blockAUser(UUID userId) {
        UserEntity userEntity = userPersistence.getUserByUserId(userId);
        UserCredentialDto response=loginServiceClient.blockUser(userEntity.getUserId());
        userEntity.setActive(false);
        return  modelMapper.map(userPersistence.update(userEntity), UserDto.class);
    }
    @Transactional
    public UserDto unblockAUser(UUID userId) {
        UserEntity userEntity = userPersistence.getUserByUserId(userId);
        UserCredentialDto response=loginServiceClient.activateUser(userEntity.getUserId());
        userEntity.setActive(false);
        return  modelMapper.map(userPersistence.update(userEntity), UserDto.class);
    }

    @Transactional
    public UserDto updateProfileImage(UUID userId, MultipartFile image) throws IOException {
        UserEntity user=userPersistence.getUserByUserId(userId);
        if(user.getProfileImage()!=null)
            profileImageRepository.deleteById(user.getProfileImage());
        ProfileImageEntity imageEntity=  ProfileImageEntity.builder()
                .imageName(image.getOriginalFilename())
                .imageType(image.getContentType())
                .imageUrl(null)
                .imageData(image.getBytes())
                .build();

        imageEntity=profileImageRepository.save(imageEntity);

        user.setProfileImage(imageEntity.getProfileImageId());
      return modelMapper.map(userPersistence.update(user),UserDto.class);

    }

    public ProfileImageEntity getProfileImage(UUID profileImageId) {
    return profileImageRepository.findById(profileImageId)
            .orElseThrow(()->new RecordNotFoundException(PROFILE_IMAGE_NOT_FOUND));
    }
}
