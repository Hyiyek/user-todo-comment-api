package com.example.homework.Schedule.controller.service;

import com.example.homework.Schedule.controller.dto.*;
import com.example.homework.Schedule.controller.enity.Schedule;
import com.example.homework.User.controller.enity.User;
import com.example.homework.Schedule.controller.repository.ScheduleRepository;
import com.example.homework.User.controller.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleService {
    private final ScheduleRepository scheduleRepository;
    private final UserRepository userRepository;

    @Transactional
    public CreateScheduleResponse save(CreateScheduleRequest request) {
        User user = userRepository.findByUsername(request.getUsername()).orElseThrow(
                () -> new IllegalStateException("존재하지 않는 유저입니다.")
        );

        Schedule schedule = new Schedule(request.getTitle(), request.getContent(), user);
        Schedule saveSchedule = scheduleRepository.save(schedule);

        return new CreateScheduleResponse(
                saveSchedule.getUser().getUsername(),
                saveSchedule.getId(),
                saveSchedule.getTitle(),
                saveSchedule.getContent()
        );
    }

    @Transactional(readOnly = true)
    public List<GetScheduleResponse> getAll(){
        List<Schedule> schedules = scheduleRepository.findAll();
        List<GetScheduleResponse> dtos = new ArrayList<>();

        for (Schedule schedule : schedules) {
            GetScheduleResponse dto = new GetScheduleResponse(
                    schedule.getId(),
                    schedule.getTitle(),
                    schedule.getContent(),
                    schedule.getUser().getUsername()
            );
            dtos.add(dto);
        }
        return dtos;
    }

    @Transactional(readOnly = true)
    public GetScheduleResponse getOne(Long scheduleId) {
        Schedule schedule = scheduleRepository.findById(scheduleId).orElseThrow(
                () -> new IllegalStateException("존재하지 않는 영화입니다.")
        );
        return new GetScheduleResponse(
                schedule.getId(),
                schedule.getTitle(),
                schedule.getContent(),
                schedule.getUser().getUsername()
        );
    }

    @Transactional
    public void delete(Long userId) {
        boolean existence = scheduleRepository.existsById(userId);
        if (!existence) {
            throw new IllegalStateException("존재하지 않는 영화입니다.");
        }
        scheduleRepository.deleteById(userId);
    }

    @Transactional
    public updateScheduleResponse update(Long memberId, updateScheduleRequest request) {
        Schedule schedule = scheduleRepository.findById(memberId)
                .orElseThrow(() -> new IllegalStateException("존재하지 않는 영화입니다."));

        schedule.update(request.getContent(), request.getTitle());

        return new updateScheduleResponse(
                schedule.getId(),
                schedule.getTitle(),
                schedule.getContent(),
                schedule.getUser().getUsername()
        );
    }
}