package com.example.bank.backend.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.bank.backend.entity.Transaction;
import com.example.bank.backend.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;

@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@DataJpaTest
class TransactionRepositoryTest {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private UserRepository userRepository;

    @DisplayName("Test para crear una transacción")
    @Test
    void testCreateTransaction() {
        User user = User.builder()
                .firstName("Juan")
                .lastName("Perez")
                .email("jperez@gmail.com")
                .accountNumber("0123456789")
                .balance(5000.0)
                .build();

        User savedUser = userRepository.save(user);

        Transaction transaction = Transaction.builder()
                .user(savedUser)
                .transactionType("deposit")
                .amount(1000.0)
                .build();

        Transaction savedTransaction = transactionRepository.save(transaction);

        assertThat(savedTransaction).isNotNull();
        assertThat(savedTransaction.getId()).isGreaterThan(0);
    }

}