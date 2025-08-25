package com.example.bank.backend.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.bank.backend.dto.UserDto;
import com.example.bank.backend.entity.User;
import com.example.bank.backend.repository.UserRepository;
import com.example.bank.backend.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;

//@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    //@InjectMocks
    private UserServiceImpl userService;

    private User user;

    @BeforeEach
    void setUp() {
        user = user.builder()
                .id(1L)
                .firstName("Cristian")
                .lastName("Ramirez")
                .email("cr12@gmail.com")
                .accountNumber("01475469")
                .balance(2000.0)
                .build();
    }

    @DisplayName("Test para obtener usuario por ID")
    @Test
    void testGetUserBalanceById(){

      //  given(userRepository.findById(1L)).willReturn(Optional.of(user));

        UserDto userDto = userService.getUserBalanceById(user.getId());

        assertThat(userDto).isNotNull();
        assertThat(userDto.getBalance()).isEqualTo(user.getBalance());
    }
}