package com.carmax.service;

import com.carmax.dto.UserDto;
import com.carmax.entity.User;

public interface UserService {
    User register(User user);
    User login(String email, String password);
    UserDto getProfile(Long userId);
}
