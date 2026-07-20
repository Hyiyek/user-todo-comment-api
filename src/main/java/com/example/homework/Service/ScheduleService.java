package com.example.homework.Service;

import com.example.homework.Enity.Schedule;
import com.example.homework.Repository.ScheduleRepository;
import com.example.homework.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleService {
    private final ScheduleRepository scheduleRepository;

    @Transactional
    public CreateScheduleResponse save(CreateScheduleRequest request) {

        Schedule schedule = new Schedule(request.getTitle(), request.getContent(), request.getUsername());

        Schedule saveSchedule = scheduleRepository.save(schedule);

        return new CreateScheduleResponse(
                saveSchedule.getUsername(),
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
                    schedule.getUsername()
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
                schedule.getUsername()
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

    public updateScheduleResponse update(Long memberId, updateScheduleRequest request) {

        Schedule schedule = scheduleRepository.findById(memberId)
                .orElseThrow(() -> new IllegalStateException("존재하지 않는 영화입니다."));

        schedule.update(request.getContent(),request.getTitle());

        return new updateScheduleResponse(
                schedule.getId(),
                schedule.getTitle(),
                schedule.getContent(),
                schedule.getUsername()

        );
    }
}
