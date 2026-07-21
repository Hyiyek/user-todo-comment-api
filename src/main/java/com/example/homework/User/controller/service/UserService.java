package com.example.homework.User.controller.service;

import com.example.homework.User.controller.dto.*;
import com.example.homework.User.controller.enity.User;
import com.example.homework.User.controller.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    @Transactional
    public CreateUserResponse save(CreateUserRequest requst){
        User user = new User(requst.getUsername(),requst.getEmail(),requst.getPassword());

        User saveUser = userRepository.save(user);

        return new CreateUserResponse(
                saveUser.getId(),
                saveUser.getUsername(),
                saveUser.getEmail(),
                saveUser.getPassword()
        );
    }

    @Transactional(readOnly = true)
    public List<GetUserResponse> getAll(){
        List<User> users = userRepository.findAll();
        List<GetUserResponse> dtos = new ArrayList<>();

        for (User user : users) {
            GetUserResponse dto = new GetUserResponse(
                    user.getId(),
                    user.getUsername(),
                    user.getEmail()
            );

            dtos.add(dto);
        }
        return dtos;
    }

    @Transactional(readOnly = true)
    public GetUserResponse getOne(Long userId){
        User users = userRepository.findById(userId).orElseThrow(
                () -> new RuntimeException("존재하지않는 유저입니다")
        );
        return new GetUserResponse(
                users.getId(),
                users.getUsername(),
                users.getEmail()
        );
    }

    @Transactional
    public void delete(Long userId) {
        boolean existence = userRepository.existsById(userId);
        if (!existence) {
            throw new IllegalStateException("존재하지 않는 유저입니다.");
        }

        userRepository.deleteById(userId);
    }

    @Transactional
    public userSignupResponse signup(userSignupRequest requestDto) {

        User user = new User(
                requestDto.getUsername(),
                requestDto.getEmail(),
                requestDto.getPassword()
        );


        User savedUser = userRepository.save(user);


        return new userSignupResponse(
                savedUser.getId(),
                savedUser.getUsername(),
                savedUser.getEmail()
        );
    }

    @Transactional // 👈 update에도 @Transactional을 붙여주시는 것이 좋습니다.
    public updateUserResponse update(Long UserId, updateUserRequest request) {

        User users = userRepository.findById(UserId)
                .orElseThrow(() -> new IllegalStateException("존재하지 않는 유저입니다."));

        users.update(request.getUsername(),request.getEmail());

        return new updateUserResponse(
                users.getId(),
                users.getUsername(),
                users.getEmail()
        );
    }
}