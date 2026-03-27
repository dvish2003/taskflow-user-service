package com.taskflow.userservice.service;

import com.taskflow.userservice.dto.UserDto;
import com.taskflow.userservice.entity.User;
import java.util.List;
import java.util.UUID;

public interface UserService {
    List<UserDto> getAllUsers();
    UserDto registerUser(User user);
    UserDto loginUser(String email, String password);
    UserDto getUserById(UUID id);
}
