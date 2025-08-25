package com.example.bank.backend.service;

import com.example.bank.backend.dto.UserDto;

public interface UserService {
    UserDto createUser(UserDto userDto);

    UserDto getUserBalanceById(Long userId);
}
