package com.example.bank.backend.service.impl;

import com.example.bank.backend.dto.UserDto;
import com.example.bank.backend.entity.User;
import com.example.bank.backend.exception.ResourceNotFoundException;
import com.example.bank.backend.mapper.UserMapper;
import com.example.bank.backend.repository.UserRepository;
import com.example.bank.backend.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;
    @Override
    public UserDto createUser(UserDto userDto) {

        User user = UserMapper.mapToUser(userDto);
        User savedUser = userRepository.save(user);
        return UserMapper.mapToUserDto(savedUser);
    }

    @Override
    public UserDto getUserBalanceById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Account does not exists with given id : " + userId));
        return UserMapper.mapToUserDto(user);
    }
}
