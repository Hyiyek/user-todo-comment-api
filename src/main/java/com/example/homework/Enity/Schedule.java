package com.example.homework.Enity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "Schedules")

public class Schedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String username;  //  유저명
    private String title;     // 제목
    private String content;    // 내용


    public Schedule(String title,String content, String username){
        this.username = username;
        this.title = title;
        this.content = content;
    }

    public void update(String title, String content){
        this.content = content;
        this.title = title;
    }
}
