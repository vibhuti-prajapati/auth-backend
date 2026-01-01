package com.example.authBackend.service;

import com.example.authBackend.dto.RegistrationDto;
import com.example.authBackend.dto.ResponseMessageDto;

public interface RegistrationService {
    ResponseMessageDto register(RegistrationDto dto);
}
