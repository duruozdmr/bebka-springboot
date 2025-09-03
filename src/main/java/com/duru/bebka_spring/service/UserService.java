package com.duru.bebka_spring.service;

import com.duru.bebka_spring.dto.request.UserRequest;
import com.duru.bebka_spring.dto.response.UserResponse;
import com.duru.bebka_spring.model.User;
import com.duru.bebka_spring.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public UserResponse createUser(UserRequest request){
        User user = new User();
        user.setName(request.getUsername());
        user.setPassword(request.getPassword());
        userRepository.save(user);

        UserResponse userResponse = new UserResponse();
        userResponse.setUsername(user.getName());
        userResponse.setMessage("Kaydedildi");
        return userResponse;
    }


    public List<User> getAllusers() {
        return null;
    }
}
