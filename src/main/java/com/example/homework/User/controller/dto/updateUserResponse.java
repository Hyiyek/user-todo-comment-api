package com.example.homework.User.controller.dto;

import lombok.Getter;

@Getter
public class updateUserResponse {
    private final Long id;
    private final String username;
    private final String email;


    public updateUserResponse(Long id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
    }
}
