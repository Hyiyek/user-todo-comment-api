package com.example.homework.Schedule.controller.dto;

import lombok.Getter;

@Getter
public class updateScheduleResponse {
    private final Long id;
    private final String title;
    private final String content;
    private final String username;

    public updateScheduleResponse(Long id, String title, String content, String username) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.username = username;
    }
}
