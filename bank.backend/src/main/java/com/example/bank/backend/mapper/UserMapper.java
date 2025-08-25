package com.example.bank.backend.mapper;

import com.example.bank.backend.dto.UserDto;
import com.example.bank.backend.entity.User;

public class UserMapper {
    public static UserDto mapToUserDto(User user){
        return new UserDto(
          user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getAccountNumber(),
                user.getBalance()
        );
    }

    public static User mapToUser(UserDto userDto){
        return new User(
                userDto.getId(),
                userDto.getFirstName(),
                userDto.getLastName(),
                userDto.getEmail(),
                userDto.getAccountNumber(),
                userDto.getBalance()
        );
    }
}
