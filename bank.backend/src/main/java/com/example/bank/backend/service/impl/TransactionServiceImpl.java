package com.example.bank.backend.service.impl;

import com.example.bank.backend.dto.TransactionDto;
import com.example.bank.backend.entity.Transaction;
import com.example.bank.backend.entity.User;
import com.example.bank.backend.exception.ResourceNotFoundException;
import com.example.bank.backend.mapper.TransactionMapper;
import com.example.bank.backend.repository.TransactionRepository;
import com.example.bank.backend.repository.UserRepository;
import com.example.bank.backend.service.TransactionService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.logging.Level;
import java.util.logging.Logger;

@Service
@AllArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private static Logger logger = Logger.getLogger(TransactionServiceImpl.class.getName());

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    @Override
    public TransactionDto createTransaction(TransactionDto transactionDto) {
        User user = userRepository.findById(transactionDto.getUserId())
                .orElseThrow(() -> {
                    logger.log(Level.SEVERE, "User not found with id: {}", transactionDto.getUserId());
                    return new ResourceNotFoundException("User not found with id: " + transactionDto.getUserId());
                });

        if ("deposit".equalsIgnoreCase(transactionDto.getTransactionType())){
            double amount = transactionDto.getAmount();
            if (amount > 10000){
                logger.info("A deposit of more than $10,000 US$ has been made: " + amount);
            }
            user.setBalance(user.getBalance() + transactionDto.getAmount());
        } else if ("withdraw".equalsIgnoreCase(transactionDto.getTransactionType())) {
            if (user.getBalance() < transactionDto.getAmount()) {
                logger.log(Level.SEVERE, "Insufficient funds for user with id: {}", user.getId());
                throw new IllegalArgumentException("Insufficients funds");
            }
            user.setBalance(user.getBalance() - transactionDto.getAmount());
        } else {
            logger.log(Level.SEVERE, "Invalid transaction type: {}", transactionDto.getTransactionType());
            throw new IllegalArgumentException("Invalid transaction type");
        }


        Transaction transaction = TransactionMapper.mapToTransaction(transactionDto, user);
        transactionRepository.save(transaction);
        userRepository.save(user);

        return TransactionMapper.mapToTransactionDto(transaction);
    }
}
