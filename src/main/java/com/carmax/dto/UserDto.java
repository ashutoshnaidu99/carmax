package com.carmax.dto;

import com.carmax.entity.Role;
import lombok.Data;

@Data
public class UserDto {
    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private Role role;
}
