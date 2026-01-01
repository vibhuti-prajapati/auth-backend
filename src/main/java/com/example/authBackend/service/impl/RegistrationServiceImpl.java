package com.example.authBackend.service.impl;

import com.example.authBackend.dto.RegistrationDto;
import com.example.authBackend.dto.ResponseMessageDto;
import com.example.authBackend.entity.User;
import com.example.authBackend.repository.UserRepository;
import com.example.authBackend.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class RegistrationServiceImpl implements RegistrationService {
    UserRepository userRepository;
    PasswordEncoder passwordEncoder;
    @Autowired
    RegistrationServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder=passwordEncoder;
    }
    @Override
    public ResponseMessageDto register(RegistrationDto dto) {
        User user = new User(dto);
        if(user!=null) {
            String encodedPass = passwordEncoder.encode(user.getPassword());
            user.setPassword(encodedPass);
            userRepository.save(user);
           return new ResponseMessageDto("registered successfully");
        }
        return  new ResponseMessageDto("failed to register ");
    }
}
