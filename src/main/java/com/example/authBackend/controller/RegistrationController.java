package com.example.authBackend.controller;

import com.example.authBackend.dto.LoginDto;
import com.example.authBackend.dto.RegistrationDto;
import com.example.authBackend.dto.ResponseMessageDto;
import com.example.authBackend.service.impl.RegistrationServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class RegistrationController {
    RegistrationServiceImpl registrationService;
    AuthenticationManager authenticationManager;
    @Autowired
    public RegistrationController(RegistrationServiceImpl registrationService, AuthenticationManager authenticationManager){
        this.registrationService =registrationService;
        this.authenticationManager=authenticationManager;
    }
    @PostMapping("/registration")
    public ResponseEntity<ResponseMessageDto> register(@RequestBody RegistrationDto dto){
        System.out.println("hey from controller :"+dto.name());
        return ResponseEntity.ok(registrationService.register(dto));
    }
    @PostMapping("/login")
    public ResponseEntity<ResponseMessageDto> register(@RequestBody LoginDto dto){
        Authentication authentication=
                authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(dto.email(),dto.password()));
        return ResponseEntity.ok(new ResponseMessageDto("login done"));
    }
}
