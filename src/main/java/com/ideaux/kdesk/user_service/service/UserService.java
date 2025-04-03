package com.ideaux.kdesk.user_service.service;

import com.ideaux.kdesk.user_service.customData.UserRole;
import com.ideaux.kdesk.user_service.entity.UserEntity;
import com.ideaux.kdesk.user_service.model.UserDto;
import com.ideaux.kdesk.user_service.service.persistence.UserServicePersistence;
import com.ideaux.kdesk.user_service.specification.UserSpecification;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    @Autowired
    UserServicePersistence userPersistence;
    @Autowired
    ModelMapper modelMapper;
    @Autowired
    UserSpecification userSpecification;

    public UserDto registerUser(UserDto userDto){
        return modelMapper.map(userPersistence.create(userDto), UserDto.class);
    }

    public List<UserDto> getAllUser(UserRole role) {
        Specification<UserEntity> userSpec=userSpecification.hasRole(role);
       return userPersistence.getAllUsers(userSpec)
               .stream()
               .map(userEntity->modelMapper.map(userEntity, UserDto.class))
               .collect(Collectors.toList());
    }
}
