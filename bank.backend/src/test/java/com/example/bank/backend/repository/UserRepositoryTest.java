package com.example.bank.backend.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.bank.backend.dto.UserDto;
import com.example.bank.backend.entity.User;
import com.example.bank.backend.service.UserService;
import com.example.bank.backend.service.impl.UserServiceImpl;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.annotation.Commit;
import org.springframework.transaction.annotation.Propagation;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    private User user;

    @DisplayName("Test para crear un usuario")
    @Test
    void testCreateUser() {
        User user1 = User.builder()
                .firstName("Pepe")
                .lastName("Lopez")
                .email("p12@gmail.com")
                .accountNumber("01475369")
                .balance(3000.0)
                .build();

        User userSaved = userRepository.save(user1);

        assertThat(userSaved).isNotNull();
        assertThat(userSaved.getId()).isGreaterThan(0);
    }
}