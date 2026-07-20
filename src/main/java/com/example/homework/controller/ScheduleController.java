package com.example.homework.controller;

import com.example.homework.Repository.ScheduleRepository;
import com.example.homework.Service.ScheduleService;
import com.example.homework.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ScheduleController {
    private final ScheduleService scheduleService;


    @PostMapping("/Schedule")
    public ResponseEntity<CreateScheduleResponse>create(@RequestBody CreateScheduleRequest request){
        CreateScheduleResponse result = scheduleService.save(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);


    }

    @GetMapping("/Schedule")
    public ResponseEntity<List<GetScheduleResponse>>getAll(){
        List<GetScheduleResponse> result = scheduleService.getAll();
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @GetMapping("/Schedule/{ScheduleId}")
    public ResponseEntity<GetScheduleResponse> getOne(@PathVariable Long ScheduleId){
        GetScheduleResponse result = scheduleService.getOne(ScheduleId);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @PutMapping("/Schedule/{ScheduleId}")
    public ResponseEntity<updateScheduleResponse> update(
            @PathVariable Long ScheduleId,
            @RequestBody updateScheduleRequest request
    ){
        updateScheduleResponse result = scheduleService.update(ScheduleId,request);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @DeleteMapping("/Schedule/{ScheduleId}")
    public ResponseEntity<Void> delete(@PathVariable Long ScheduleId){
        scheduleService.delete(ScheduleId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}

