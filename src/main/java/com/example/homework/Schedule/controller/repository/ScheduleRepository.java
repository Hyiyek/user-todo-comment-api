package com.example.homework.Schedule.controller.repository;

import com.example.homework.Schedule.controller.enity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScheduleRepository extends JpaRepository<Schedule,Long> {
}
