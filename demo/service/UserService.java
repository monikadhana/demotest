package com.practice.demo.service;

import com.practice.demo.dto.UserRequest;
import com.practice.demo.dto.UserResponse;
import com.practice.demo.entity.User;
import com.practice.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public UserResponse createuser(UserRequest request){
        if(userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("User already exists");
        }
        User user = User.builder()
                .name(request.getName())
                .age(request.getAge())
                .email(request.getEmail())
                .build();
        User savedUser = userRepository.save(user);
        return mapToResponse(savedUser);
    }

    public List<UserResponse> getAllUsers(){
        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public UserResponse getUserById(Long id){
        if(!userRepository.existsById(id)){
            throw new RuntimeException("User not found");
        }
        User user = userRepository.getById(id);
        return mapToResponse(user);
    }

    public UserResponse updateUser(UserRequest request, Long id){
        if(!userRepository.existsById(id)){
            throw new RuntimeException("email not found");
        }
        User user = User.builder()
                .name(request.getName())
                .age(request.getAge())
                .email(request.getEmail())
                .build();

        User updatedUser = userRepository.save(user);
        UserResponse response = UserResponse.builder()
                .userId(id)
                .name(updatedUser.getName())
                .age(updatedUser.getAge())
                .email(updatedUser.getEmail())
                .build();
        return response;
    }

    public String deleteById(Long id){
        if(!userRepository.existsById(id)){
            throw new RuntimeException("User not found");
        }
        userRepository.deleteById(id);
        return "user deleted with"+ id;
    }

    private UserResponse mapToResponse(User response){
        UserResponse responses = UserResponse.builder()
                .userId(response.getUserId())
                .name(response.getName())
                .age(response.getAge())
                .email(response.getEmail())
                .build();

        return responses;
    }
}
