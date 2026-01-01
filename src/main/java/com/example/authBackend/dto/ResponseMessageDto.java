package com.example.authBackend.dto;

public record ResponseMessageDto (
        String message
){
    @Override
    public String message() {
        return message;
    }
}
