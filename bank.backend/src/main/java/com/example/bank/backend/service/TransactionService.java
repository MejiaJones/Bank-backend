package com.example.bank.backend.service;

import com.example.bank.backend.dto.TransactionDto;

public interface TransactionService {
    TransactionDto createTransaction(TransactionDto transactionDto);
}
