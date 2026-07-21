package com.example.homework.User.controller;

import com.example.homework.User.controller.dto.*;
import com.example.homework.User.controller.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {
    private UserService userService;



    @PostMapping("/users")
    public ResponseEntity<CreateUserResponse> create(@RequestBody CreateUserRequest request){
        CreateUserResponse result = userService.save(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);


    }

    @PostMapping("/users/signup")
    public ResponseEntity<userSignupResponse> signup(
            @Valid @RequestBody userSignupRequest request
    ) {
        userSignupResponse result = userService.signup(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @GetMapping("/users")
    public ResponseEntity<List<GetUserResponse>>getAll(){
        List<GetUserResponse> result = userService.getAll();
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @GetMapping("/users/{usersId}")
    public ResponseEntity<GetUserResponse> getOne(@PathVariable Long ScheduleId){
        GetUserResponse result = userService.getOne(ScheduleId);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @PutMapping("/users/{usersId}")
    public ResponseEntity<updateUserResponse> update(
            @PathVariable Long ScheduleId,
            @RequestBody updateUserRequest request
    ){
        updateUserResponse result = userService.update(ScheduleId,request);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @DeleteMapping("/users/{usersId}")
    public ResponseEntity<Void> delete(@PathVariable Long UserId, @PathVariable String usersId){
        userService.delete(UserId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
