package com.example.bank.backend.controller;

import com.example.bank.backend.dto.UserDto;
import com.example.bank.backend.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("/accounts")
public class UserController {

    private UserService userService;

    //Build Add User REST API
    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody @Valid UserDto userDto){
        UserDto savedUser = userService.createUser(userDto);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    //Build Get Balance REST API
    @GetMapping("{id}/balance")
    public ResponseEntity<UserDto> getUserBalanceById(@PathVariable("id") Long userId){
        UserDto userDto = userService.getUserBalanceById(userId);
        return ResponseEntity.ok(userDto);
    }

}
