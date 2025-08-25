package com.example.bank.backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private Long id;
    @NotBlank(message = "Please add the first name")
    private String firstName;
    @NotBlank(message = "Please add the last name")
    private String lastName;
    @NotBlank(message = "Please add your email")
    @Email(message = "Please add your email")
    private String email;
    @NotBlank(message = "Please add the account number")
    private String accountNumber;
    private Double balance;

}
