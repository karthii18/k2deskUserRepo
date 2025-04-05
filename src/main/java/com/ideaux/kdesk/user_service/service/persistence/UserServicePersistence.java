package com.ideaux.kdesk.user_service.service.persistence;

import com.ideaux.kdesk.user_service.constants.ErrorMessages;
import com.ideaux.kdesk.user_service.entity.UserEntity;
import com.ideaux.kdesk.user_service.exception.DuplicateRecordException;
import com.ideaux.kdesk.user_service.exception.RecordNotFoundException;
import com.ideaux.kdesk.user_service.model.UserDto;
import com.ideaux.kdesk.user_service.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

import static com.ideaux.kdesk.user_service.constants.ErrorMessages.USER_ALREADY_EXISTS;
import static com.ideaux.kdesk.user_service.constants.ErrorMessages.USER_NOT_EXISTS;

@Service
public class UserServicePersistence {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;



    public UserEntity create(UserDto userDto) {
        if( userRepository.existsByPhoneNumberAndRole(userDto.getPhoneNumber(),userDto.getRole()))
            throw  new DuplicateRecordException(USER_ALREADY_EXISTS);

        UserEntity userEntity = modelMapper.map(userDto, UserEntity.class);
        return userRepository.save(userEntity);

    }

    public UserEntity getUserByUserId(UUID userId) {

        return userRepository.findById(userId)
                .orElseThrow(()->new RecordNotFoundException(
                        String.format(USER_NOT_EXISTS,userId)));

    }
    public UserEntity update(UserEntity userEntity) {


        return userRepository.save(userEntity);

    }
    public void deleteUser(UUID userId) {

       userRepository.deleteById(userId);

    }

    public List<UserEntity> getAllUsers(Specification<UserEntity> userSpec) {
        return userRepository.findAll(userSpec);

    }
}
