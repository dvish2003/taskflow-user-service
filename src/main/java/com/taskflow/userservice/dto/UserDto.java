package com.taskflow.userservice.dto;

import com.taskflow.userservice.entity.Role;
import lombok.Data;
import java.util.UUID;

@Data
public class UserDto {
    private UUID id;
    private String fullName;
    private String email;
    private Role role;
}
