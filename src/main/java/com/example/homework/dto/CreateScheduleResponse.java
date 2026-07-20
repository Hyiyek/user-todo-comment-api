package com.example.homework.dto;

import lombok.Getter;

@Getter
public class CreateScheduleResponse {

    private final Long id;
    private final String title;
    private final String content;
    private final String username;

    public CreateScheduleResponse(String username, Long id, String title, String content) {

        this.id = id;
        this.title = title;
        this.content = content;
        this.username = username;
    }
}
