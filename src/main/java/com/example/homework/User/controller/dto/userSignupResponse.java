package com.example.homework.User.controller.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class userSignupResponse {
    private final Long id;
    private final String username;
    private final String email;


    public userSignupResponse(Long id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
    }
}
