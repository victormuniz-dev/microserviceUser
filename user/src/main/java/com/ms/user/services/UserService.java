package com.ms.user.services;

import org.springframework.stereotype.Service;

import com.ms.user.repositories.UserRepository;
import com.ms.user.models.UserModel;

import jakarta.transaction.Transactional;
import lombok.Builder;

@Builder
@Service 
public class UserService {

    final UserRepository userRepository;
    
    @Transactional
    public UserModel save(UserModel userModel){
        return userRepository.save(userModel);
    }

    
}
